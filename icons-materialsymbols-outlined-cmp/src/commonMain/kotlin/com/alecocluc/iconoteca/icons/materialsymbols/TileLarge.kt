package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TileLarge: ImageVector
    get() {
        if (_TileLarge != null) {
            return _TileLarge!!
        }
        _TileLarge = ImageVector.Builder(
            name = "TileLarge",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 615f)
                lineTo(428f, 615f)
                lineTo(428f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(533f, 840f)
                lineTo(533f, 615f)
                lineTo(840f, 615f)
                lineTo(840f, 840f)
                lineTo(533f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(368f, 780f)
                lineTo(368f, 675f)
                lineTo(180f, 675f)
                lineTo(180f, 780f)
                close()
                moveTo(593f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 675f)
                lineTo(593f, 675f)
                lineTo(593f, 780f)
                close()
                moveTo(120f, 510f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 510f)
                lineTo(120f, 510f)
                close()
                moveTo(274f, 727f)
                close()
                moveTo(687f, 727f)
                close()
            }
        }.build()
        return _TileLarge!!
    }

@Suppress("ObjectPropertyName")
private var _TileLarge: ImageVector? = null
