package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Margin: ImageVector
    get() {
        if (_Margin != null) {
            return _Margin!!
        }
        _Margin = ImageVector.Builder(
            name = "Margin",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(275f, 353f)
                lineTo(275f, 275f)
                lineTo(353f, 275f)
                lineTo(353f, 353f)
                lineTo(275f, 353f)
                close()
                moveTo(441f, 352f)
                lineTo(442f, 273f)
                lineTo(521f, 274f)
                lineTo(520f, 353f)
                lineTo(441f, 352f)
                close()
                moveTo(608f, 353f)
                lineTo(608f, 275f)
                lineTo(686f, 275f)
                lineTo(686f, 353f)
                lineTo(608f, 353f)
                close()
                moveTo(275f, 519f)
                lineTo(275f, 441f)
                lineTo(353f, 441f)
                lineTo(353f, 519f)
                lineTo(275f, 519f)
                close()
                moveTo(441f, 518f)
                lineTo(442f, 439f)
                lineTo(521f, 440f)
                lineTo(520f, 519f)
                lineTo(441f, 518f)
                close()
                moveTo(608f, 519f)
                lineTo(608f, 441f)
                lineTo(686f, 441f)
                lineTo(686f, 519f)
                lineTo(608f, 519f)
                close()
            }
        }.build()
        return _Margin!!
    }

@Suppress("ObjectPropertyName")
private var _Margin: ImageVector? = null
