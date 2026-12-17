package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.NoDrinks: ImageVector
    get() {
        if (_NoDrinks != null) {
            return _NoDrinks!!
        }
        _NoDrinks = ImageVector.Builder(
            name = "NoDrinks",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(564f, 478f)
                lineTo(522f, 436f)
                lineTo(624f, 325f)
                lineTo(411f, 325f)
                lineTo(351f, 265f)
                lineTo(679f, 265f)
                lineTo(762f, 184f)
                lineTo(270f, 184f)
                lineTo(206f, 120f)
                lineTo(793f, 120f)
                quadTo(812.92f, 120f, 825.46f, 133.81f)
                quadTo(838f, 147.62f, 838f, 164.79f)
                quadTo(838f, 173f, 835f, 180.93f)
                quadTo(832f, 188.86f, 826f, 196f)
                lineTo(564f, 478f)
                close()
                moveTo(466f, 380f)
                close()
                moveTo(270f, 840f)
                quadTo(257.25f, 840f, 248.63f, 831.32f)
                quadTo(240f, 822.65f, 240f, 809.82f)
                quadTo(240f, 797f, 248.63f, 788.5f)
                quadTo(257.25f, 780f, 270f, 780f)
                lineTo(450f, 780f)
                lineTo(450f, 535f)
                lineTo(82f, 168f)
                quadTo(73f, 159.5f, 73f, 146.75f)
                quadTo(73f, 134f, 81.61f, 125f)
                quadTo(91f, 116f, 103.47f, 116f)
                quadTo(115.93f, 116f, 125f, 125f)
                lineTo(835f, 835f)
                quadTo(844f, 844f, 844f, 856f)
                quadTo(844f, 868f, 834.95f, 877f)
                quadTo(825.89f, 886f, 813.45f, 886f)
                quadTo(801f, 886f, 792f, 877f)
                lineTo(511f, 596f)
                lineTo(510f, 780f)
                lineTo(690f, 780f)
                quadTo(702.75f, 780f, 711.38f, 788.68f)
                quadTo(720f, 797.35f, 720f, 810.18f)
                quadTo(720f, 823f, 711.38f, 831.5f)
                quadTo(702.75f, 840f, 690f, 840f)
                lineTo(270f, 840f)
                close()
            }
        }.build()
        return _NoDrinks!!
    }

@Suppress("ObjectPropertyName")
private var _NoDrinks: ImageVector? = null
