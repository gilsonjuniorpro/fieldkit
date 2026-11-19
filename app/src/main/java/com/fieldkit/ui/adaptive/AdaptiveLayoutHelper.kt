package com.fieldkit.ui.adaptive

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AdaptiveLayoutHelper @Inject constructor() {

    fun shouldShowTwoPaneLayout(widthDp: Int): Boolean {
        return widthDp >= 840 // WindowSizeClass.EXPANDED (Tablets/Desktops/Foldables abertos)
    }

    fun getWindowSizeClass(widthDp: Int): WindowSizeClass {
        return when {
            widthDp < 600 -> WindowSizeClass.COMPACT
            widthDp in 600..839 -> WindowSizeClass.MEDIUM
            else -> WindowSizeClass.EXPANDED
        }
    }
}
