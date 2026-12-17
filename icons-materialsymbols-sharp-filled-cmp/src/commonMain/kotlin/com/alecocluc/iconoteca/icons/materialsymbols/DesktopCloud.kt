package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.DesktopCloud: ImageVector
    get() {
        if (_DesktopCloud != null) {
            return _DesktopCloud!!
        }
        _DesktopCloud = ImageVector.Builder(
            name = "DesktopCloud",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 550f)
                lineTo(620f, 550f)
                quadTo(657.8f, 550f, 683.9f, 523.39f)
                quadTo(710f, 496.78f, 710f, 458.89f)
                quadTo(710f, 421f, 682.94f, 395f)
                quadTo(655.88f, 369f, 618f, 369f)
                lineTo(609f, 369f)
                lineTo(608f, 360f)
                quadTo(601f, 312f, 564.74f, 281f)
                quadTo(528.47f, 250f, 480.12f, 250f)
                quadTo(442f, 250f, 411f, 270f)
                quadTo(380f, 290f, 363f, 325f)
                lineTo(360f, 330f)
                lineTo(354f, 331f)
                quadTo(310.21f, 332.83f, 280.11f, 364.48f)
                quadTo(250f, 396.12f, 250f, 440.14f)
                quadTo(250f, 486f, 282.08f, 518f)
                quadTo(314.17f, 550f, 360f, 550f)
                close()
                moveTo(334f, 840f)
                lineTo(334f, 780f)
                lineTo(420f, 780f)
                lineTo(420f, 680f)
                lineTo(80f, 680f)
                lineTo(80f, 120f)
                lineTo(880f, 120f)
                lineTo(880f, 680f)
                lineTo(540f, 680f)
                lineTo(540f, 780f)
                lineTo(626f, 780f)
                lineTo(626f, 840f)
                lineTo(334f, 840f)
                close()
            }
        }.build()
        return _DesktopCloud!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopCloud: ImageVector? = null
