# FieldKit — Mobile Field Inspection Android Application

FieldKit is an offline-first Android application designed for property field inspections (entry and exit real estate inspections). Built with Kotlin and modern Android Jetpack libraries, FieldKit enables field technicians to conduct thorough inspections, complete room-by-room checklists with conditional validation, capture and manage photo evidence, collect digital signatures, and generate immutable PDF reports natively—even when operating entirely without internet connectivity (Airplane Mode).

When connectivity is restored, FieldKit automatically queues pending inspection records and media files through an idempotent background synchronization pipeline.

---

## 📱 Screenshots & UI Showcase (Telas do Aplicativo)

Capturas de tela reais geradas diretamente do aplicativo em execução no dispositivo **Pixel 10 Pro**, organizadas por funcionalidade:

### 🏢 Feature 1: Gestão e Detalhes da Vistoria (Inspection Management & Dashboard)

| Lista de Vistorias | Detalhes da Vistoria | Central de Sincronização |
|:---:|:---:|:---:|
| <img src="docs/screenshots/01_inspection_list.png" width="280"/> | <img src="docs/screenshots/02_inspection_detail.png" width="280"/> | <img src="docs/screenshots/06_sync_center.png" width="280"/> |
| **Tela 1:** Lista de Vistorias, busca em tempo real e filtros de status | **Tela 2:** Detalhes da Vistoria, dados do imóvel e cômodos | **Tela 6:** Central de Sincronização e fila de transmissão |

---

### 📝 Feature 2: Preenchimento, Evidências e Assinatura Digital (Checklist, Media & Signatures)

| Checklist por Cômodo | Galeria de Evidências | Assinatura Digital |
|:---:|:---:|:---:|
| <img src="docs/screenshots/03_checklist.png" width="280"/> | <img src="docs/screenshots/04_evidences.png" width="280"/> | <img src="docs/screenshots/05_signature.png" width="280"/> |
| **Tela 3:** Preenchimento de Checklist com autossalvamento | **Tela 4:** Galeria e registro de evidências fotográficas | **Tela 5:** Coleta de Assinatura Biometrica Digital |

---

## 🌐 Localization (Idiomas Suportados)

FieldKit possui suporte nativo à internacionalização:
- 🇺🇸 **English (Default)** (`res/values/strings.xml`)
- 🇧🇷 **Portuguese - Brazil** (`res/values-pt-rBR/strings.xml`)

A seleção de idiomas é atualizada dinamicamente de acordo com a preferência do dispositivo Android.

---

## 🏛️ System Architecture

FieldKit strictly follows **Clean Architecture** principles and modern Android architectural guidelines, utilizing an **Offline-First**, **MVVM/MVI with Unidirectional Data Flow (UDF)**, and **Single Source of Truth (SSOT)** approach.

```
                  ┌────────────────────────────────────────┐
                  │          Jetpack Compose UI            │
                  └───────────────────▲────────────────────┘
                                      │ Emits UiState (StateFlow)
                                      │ Receives User Intents
                  ┌───────────────────┴────────────────────┐
                  │               ViewModel                │
                  └───────────────────▲────────────────────┘
                                      │ Collects Flow / Invokes Suspends
                  ┌───────────────────┴────────────────────┐
                  │          Repository Layer              │
                  │   (Domain Contracts & Mapping)         │
                  └─────────▲──────────────────────▲───────┘
                            │                      │
             ┌──────────────┴───────────┐  ┌───────┴──────────────┐
             │   Room Database (SSOT)   │  │   WorkManager Queue  │
             │  (Local SQLite Storage)  │  │ & Mock Remote Data   │
             └──────────────────────────┘  └──────────────────────┘
```

### 1. Presentation Layer (Jetpack Compose & MVVM/MVI)
- **Declarative UI:** Built entirely with **Jetpack Compose** and **Material 3**, supporting dynamic dark/light themes, flexible layouts, and accessibility standards.
- **Unidirectional Data Flow (UDF):** `ViewModel` instances receive user actions (e.g., search queries, checklist input, photo deletion) and expose immutable `StateFlow<UiState>` objects.
- **State Management:** Screens subscribe to state flow updates respecting the Compose lifecycle, cleanly representing loading states, saved drafts, conditional validation errors, and progress indicators.

### 2. Domain Layer
- **Pure Kotlin Domain Models:** Domain models (`Inspection`, `InspectionSection`, `ChecklistItem`, `Evidence`, `Signature`, `SyncOperation`) are independent of Room annotations, Retrofit DTOs, or Android framework classes.
- **Business Logic & Rules:** Encapsulates conditional rules (e.g., mandatory problem description and photo evidence when damage is reported).

### 3. Data & Storage Layer (Single Source of Truth)
- **Room Database as SSOT:** All application data is persisted locally in SQLite via **Room Database** (`FieldKitDatabase`). The UI reads exclusively from Room reactivity using `kotlinx.coroutines.flow.Flow`.
- **Repository Pattern:** Interfaces (`InspectionRepository`, `ChecklistRepository`, `EvidenceRepository`, `SignatureRepository`, `SyncRepository`) decouple domain components from local persistence and network operations.
- **Private Media File Storage:** Photo captures and generated documents are stored in the application's internal private directory (`context.filesDir/evidences`), avoiding external storage permissions and ensuring data privacy.

### 4. Background Synchronization & Idempotency
- **Persisted Sync Queue:** Pending operations (`SyncOperation`) are enqueued directly into Room within database transactions (`Room.withTransaction`).
- **Idempotency Keys:** Every sync payload is tagged with a unique `idempotencyKey` (UUID). If network drops cause retries, the server can safely deduplicate incoming requests.
- **WorkManager Integration:** `SyncWorker` processes pending operations asynchronously when `NetworkType.CONNECTED` is satisfied, handling failures with exponential backoff.

### 5. Native Offline PDF Report Generation
- **Airplane Mode Generation:** PDF reports are rendered locally using Android's native `android.graphics.pdf.PdfDocument` and `Canvas` APIs, requiring zero network calls or third-party cloud engines.
- **Secure File Sharing:** Reports are stored in internal storage and exposed for external sharing via `androidx.core.content.FileProvider`.

---

## 📂 Project Directory Structure

```
com.fieldkit
├── FieldKitApplication.kt      # @HiltAndroidApp application entrypoint
├── MainActivity.kt             # Single-activity host annotated with @AndroidEntryPoint
├── data
│   ├── local
│   │   ├── FieldKitDatabase.kt # Room database definition (version 12)
│   │   ├── Converters.kt       # Type converters for enums and JSON structures
│   │   ├── dao                 # DAOs: InspectionDao, ChecklistDao, EvidenceDao, SignatureDao, SyncOperationDao, etc.
│   │   └── entity              # Room Entities & Mappers (toDomainModel / toEntity)
│   ├── remote                  # RestApiAdapter and DTOs for simulated server interaction
│   └── repository              # Repository implementations (e.g., InspectionRepositoryImpl)
├── di                          # Hilt Modules (DatabaseModule, RepositoryModule)
├── domain
│   ├── model                   # Pure domain models (Inspection, ChecklistItem, Evidence, Signature, etc.)
│   └── repository              # Repository interfaces
├── ui
│   ├── adaptive                # WindowSizeClass and AdaptiveLayoutHelper
│   ├── annotation              # Photo Annotation screen and ViewModel
│   ├── asset                   # Asset Scanner screen and ViewModel
│   ├── checklist               # Checklist screen, ViewModel, and UiState
│   ├── comparator              # Side-by-side photo comparator screen and ViewModel
│   ├── evidence                # Photo evidence gallery screen and ViewModel
│   ├── incident                # Incident list screen and ViewModel
│   ├── inspection
│   │   ├── detail              # Inspection detail view
│   │   └── list                # Inspection list view with search and status filters
│   ├── meter                   # Meter reading screen and ViewModel
│   ├── navigation              # Navigation Compose graph (FieldKitNavGraph, Screen)
│   ├── signature               # Digital signature collection screen and ViewModel
│   ├── sync                    # Sync Center visual status screen and ViewModel
│   └── theme                   # Material 3 colors, typography, and shapes
├── util                        # FileManager, PdfReportGenerator, ComparativePdfReportGenerator, ZipExporter, etc.
└── worker                      # WorkManager background SyncWorker
```

---

## 🛠️ Technology Stack & Libraries

| Capability | Library / Tool |
|---|---|
| **Language** | Kotlin 2.2.10 |
| **UI Framework** | Jetpack Compose & Material 3 |
| **Architecture** | MVVM / MVI with StateFlow & Coroutines |
| **Dependency Injection** | Hilt 2.60.1 & KSP 2.3.9 |
| **Local Persistence** | Room Database 2.8.5 |
| **Background Processing** | WorkManager 2.9.1 |
| **Navigation** | Navigation Compose 2.8.5 |
| **Localization** | Multi-language i18n (en, pt-BR) |
| **Testing** | JUnit 4, Kotlinx Coroutines Test, Turbine |
| **CI / CD** | GitHub Actions Workflows |
| **Build System** | Android Gradle Plugin (AGP) 9.5.1 |

---

## 🚀 Getting Started & Building

### Prerequisites
- **Android Studio:** Ladybug / 2024.2.1 or newer.
- **JDK:** Version 17 or 21.
- **Android SDK:** `compileSdk = 35`, `minSdk = 34`, `targetSdk = 35`.

### Building the Application
To build the debug APK, execute:
```bash
./gradlew app:assembleDebug
```

### Running Unit Tests
To execute all local unit tests across repositories, ViewModels, DAOs, and mappers:
```bash
./gradlew app:testDebugUnitTest
```
