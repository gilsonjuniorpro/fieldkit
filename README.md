# FieldKit — Mobile Field Inspection Android Application

FieldKit is an offline-first Android application designed for property field inspections (entry and exit real estate inspections). Built with Kotlin and modern Android Jetpack libraries, FieldKit enables field technicians to conduct thorough inspections, complete room-by-room checklists with conditional validation, capture and manage photo evidence, collect digital signatures, and generate immutable PDF reports natively—even when operating entirely without internet connectivity (Airplane Mode).

When connectivity is restored, FieldKit automatically queues pending inspection records and media files through an idempotent background synchronization pipeline.

---

## 📱 Screenshots & UI Showcase (Telas do Aplicativo)

FieldKit features a modern **Material 3** user interface designed for high performance and readability during field operations. Below is the visual layout overview of all application screens:

### 1. Inspection List Screen (Lista de Vistorias)
Filter, search, and manage pending, in-progress, and completed real estate inspections.
```
┌────────────────────────────────────────────────────────┐
│  FieldKit — Vistorias de Campo                   [🔄]  │
├────────────────────────────────────────────────────────┤
│  🔍 Buscar por título, cliente ou endereço...         │
│  [ Todas ]  [ Pendente ]  [ Em Andamento ]  [ Concluída]│
├────────────────────────────────────────────────────────┤
│  🏢 Vistoria Apto 101 — Entrada                        │
│     Rua das Flores, 123 - Centro                       │
│     Cliente: João Silva | Status: EM ANDAMENTO         │
├────────────────────────────────────────────────────────┤
│  🏠 Vistoria Casa Sobrado — Saída                      │
│     Av. Paulista, 1000 - Bela Vista                    │
│     Cliente: Maria Oliveira | Status: PENDENTE         │
└────────────────────────────────────────────────────────┘
```

### 2. Inspection Detail Screen (Detalhes da Vistoria)
Overview of property details, rooms status, and quick action shortcuts.
```
┌────────────────────────────────────────────────────────┐
│  ← Detalhes da Vistoria                                │
├────────────────────────────────────────────────────────┤
│  Vistoria Apto 101 — Entrada                           │
│  Endereço: Rua das Flores, 123 - Centro                │
│  Cliente: João Silva                                   │
│  Data Agendada: 01/01/2026                             │
├────────────────────────────────────────────────────────┤
│  [ 📝 Preencher Checklist ]                            │
│  [ 📷 Ver Evidências Fotográficas ]                    │
│  [ ✍️ Coletar Assinatura Digital ]                     │
│  [ 📄 Gerar Relatório PDF Offline ]                    │
├────────────────────────────────────────────────────────┤
│  Cômodos da Vistoria:                                  │
│  • Sala de Estar (5/5 itens concluídos)  [✓]           │
│  • Cozinha (3/5 itens concluídos)       [⏳]           │
└────────────────────────────────────────────────────────┘
```

### 3. Room Checklist Screen (Checklist por Cômodo)
Interactive checklist with conditional validation rules (requires photo on issue).
```
┌────────────────────────────────────────────────────────┐
│  ← Checklist da Vistoria (Cozinha)           [Salvo ✓] │
├────────────────────────────────────────────────────────┤
│  Pintura das Paredes                                   │
│  [ Em Bom Estado  ▼ ]                                  │
│                                                        │
│  Apresenta dano/ocorrência?  [ Switch: ON 🟢 ]          │
│  ✏️ Descrição detalhada da ocorrência:                  │
│  ┌──────────────────────────────────────────────────┐  │
│  │ Infiltração próxima ao rodapé                    │  │
│  └──────────────────────────────────────────────────┘  │
│  ⚠️ Anexo de foto obrigatório para este dano           │
└────────────────────────────────────────────────────────┘
```

### 4. Photo Evidence Gallery (Galeria de Evidências Fotográficas)
Capture, view, categorize, and annotate photo evidence recorded during inspection.
```
┌────────────────────────────────────────────────────────┐
│  ← Evidências Fotográficas                             │
├────────────────────────────────────────────────────────┤
│  [ ➕ Adicionar Foto Capturada ]                        │
├────────────────────────────────────────────────────────┤
│  📷 [Foto: Parede Cozinha]                             │
│     Cômodo: Cozinha | Data: 10/03/2026                 │
│     [ ✏️ Anotar / Desenhar ]   [ 🗑️ Excluir ]           │
│                                                        │
│  📷 [Foto: Azulejo Trincado]                           │
│     Cômodo: Banheiro | Data: 10/03/2026                │
│     [ ✏️ Anotar / Desenhar ]   [ 🗑️ Excluir ]           │
└────────────────────────────────────────────────────────┘
```

### 5. Digital Signature Collection (Coleta de Assinatura Digital)
Capture biometric signature with full signer metadata (Inspector, Tenant, Owner).
```
┌────────────────────────────────────────────────────────┐
│  ← Coleta de Assinatura Digital                        │
├────────────────────────────────────────────────────────┤
│  Nome Completo: [ João da Silva                      ] │
│  Papel:         [ Inquilino / Vistoriado            ] │
│  Documento:     [ CPF 123.456.789-00                ] │
├────────────────────────────────────────────────────────┤
│  Painel de Assinatura (Desenho a mão livre):           │
│  ┌──────────────────────────────────────────────────┐  │
│  │  ~~~~~~~~~~ João da Silva ~~~~~~~~~~             │  │
│  └──────────────────────────────────────────────────┘  │
│  [ 🔄 Limpar ]          [ 💾 Confirmar e Salvar ]      │
└────────────────────────────────────────────────────────┘
```

### 6. Sync Center (Central de Sincronização)
Monitor pending network upload operations, idempotency keys, and background sync worker status.
```
┌────────────────────────────────────────────────────────┐
│  ← Central de Sincronização                            │
├────────────────────────────────────────────────────────┤
│  Fila de Transmissão Pendente: 2 operações              │
├────────────────────────────────────────────────────────┤
│  🔄 Op #1: UPLOAD Vistoria Apto 101                    │
│     Chave Idempotente: 8f92a1bc-3d4e-4f12...           │
│     Status: PENDENTE | Retentativas: 0                 │
│                                                        │
│  🔄 Op #2: UPLOAD Foto Evidência Cozinha               │
│     Chave Idempotente: 1a2b3c4d-5e6f-7a8b...           │
│     Status: PENDENTE | Retentativas: 0                 │
├────────────────────────────────────────────────────────┤
│  [ 🚀 Sincronizar Agora (WorkManager) ]                │
└────────────────────────────────────────────────────────┘
```

### 7. Photo Annotation & Drawing (Anotações em Fotos)
Draw markup arrows, highlight circles, and add text annotations directly on captured photos.
```
┌────────────────────────────────────────────────────────┐
│  ← Anotações na Evidência                              │
├────────────────────────────────────────────────────────┤
│  ┌──────────────────────────────────────────────────┐  │
│  │  🔴 [ Círculo: Infiltração ]                     │  │
│  │  ➡️ [ Seta: Trinca no Azulejo ]                  │  │
│  └──────────────────────────────────────────────────┘  │
│  [ 🔴 Vermelho ]  [ 🟡 Amarelo ]  [ 🔵 Azul ]            │
│  [ 💾 Salvar Imagem Anotada ]                          │
└────────────────────────────────────────────────────────┘
```

### 8. Utility Meter Readings (Leitura de Medidores)
Compare water, gas, and electricity consumption meters between Entry and Exit inspections.
```
┌────────────────────────────────────────────────────────┐
│  ← Leitura de Medidores (Água / Luz / Gás)             │
├────────────────────────────────────────────────────────┤
│  Tipo de Medidor: [ Medidor de Energia Elétrica (Luz) ]│
│  Leitura Atual (kWh):  [ 12450.80 ]                    │
│  Foto do Leitor:       [ 📷 Selecionada ]               │
├────────────────────────────────────────────────────────┤
│  [ 💾 Salvar Leitura do Medidor ]                       │
└────────────────────────────────────────────────────────┘
```

### 9. Incidents & Damage Tracking (Ocorrências e Avarias)
Track severe damages, repair cost estimations, and maintenance notes.
```
┌────────────────────────────────────────────────────────┐
│  ← Ocorrências e Avarias                               │
├────────────────────────────────────────────────────────┤
│  ⚠️ Infiltração Teto Banheiro                          │
│     Cômodo: Banheiro | Severidade: [ GRAVE 🔴 ]        │
│     Custo Estimado: R$ 450,00                          │
│     Descrição: Vazamento vindo do apartamento superior │
└────────────────────────────────────────────────────────┘
```

### 10. Asset Scanner (QR Code / NFC / Barcode)
Scan equipment barcodes, NFC tags, and QR codes to track appliances and serial numbers.
```
┌────────────────────────────────────────────────────────┐
│  ← Identificação de Ativos (QR/NFC)                    │
├────────────────────────────────────────────────────────┤
│  Código / Tag: [ QR-AC-101                         ]   │
│  [ 🔍 Buscar Histórico do Ativo ]                      │
├────────────────────────────────────────────────────────┤
│  Ativo Encontrado: Ar Condicionado Inverter 12000 BTUs │
│  Código: QR-AC-101 (QR_CODE)                           │
│  Número de Série: SN-99821-AC                          │
└────────────────────────────────────────────────────────┘
```

### 11. Side-by-Side Photo Comparator (Comparativo de Fotos Lado a Lado)
Compare Entry vs Exit inspection photos side-by-side for exact damage attribution.
```
┌────────────────────────────────────────────────────────┐
│  ← Comparativo Lado a Lado (Fotos)                     │
├────────────────────────────────────────────────────────┤
│  Sala de Estar — Pintura da Parede Principal           │
│  ┌────────────────────────┬─────────────────────────┐  │
│  │  ENTRADA:              │  SAÍDA:                 │  │
│  │  📷 Parede Limpa       │  📷 Manchada / Riscada  │  │
│  └────────────────────────┴─────────────────────────┘  │
└────────────────────────────────────────────────────────┘
```

---

## 🌐 Localization (Idiomas Suportados)

FieldKit supports multi-language internationalization out of the box:
- 🇺🇸 **English (Default)** (`res/values/strings.xml`)
- 🇧🇷 **Portuguese - Brazil** (`res/values-pt-rBR/strings.xml`)

Language selection updates dynamically according to the user's Android system locale settings.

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

---

## 📋 Features Overview

1. **Inspection Management:** View daily/weekly inspections, filter by status (`PENDING`, `IN_PROGRESS`, `COMPLETED`, `CANCELLED`), and search by client, address, or title.
2. **Offline Checklist:** Complete room-by-room inspection sections with conditional validation (mandatory photo and issue description for damaged items).
3. **Draft Autosave:** Automatic reactivity updates Room persistence upon every user interaction.
4. **Photo Evidence Gallery:** Manage captured photo evidences categorized per room or item.
5. **Digital Signature:** Collect digital signatures with signer metadata (Name, Role, Document).
6. **Native PDF Report Generation:** Generate printable A4 PDF inspection reports offline in Airplane Mode.
7. **Sync Center:** View pending transmission queues and trigger background synchronization.
8. **Photo Annotations:** Draw annotations directly on captured photos.
9. **Utility Meter Readings:** Record and compare gas, water, and electricity consumption.
10. **Asset Identification:** Scan QR Code, NFC tags, and barcodes for asset verification.
11. **Comparative PDF Reports:** Generate side-by-side Entry vs Exit PDF reports.
