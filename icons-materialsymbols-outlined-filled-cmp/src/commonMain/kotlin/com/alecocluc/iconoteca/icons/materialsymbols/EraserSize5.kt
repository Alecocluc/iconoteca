package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.EraserSize5: ImageVector
    get() {
        if (_EraserSize5 != null) {
            return _EraserSize5!!
        }
        _EraserSize5 = ImageVector.Builder(
            name = "EraserSize5",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(400f, 840f)
                quadTo(283f, 840f, 201.5f, 758.5f)
                quadTo(120f, 677f, 120f, 560f)
                quadTo(120f, 506f, 140.5f, 455.5f)
                quadTo(161f, 405f, 202f, 363f)
                lineTo(364f, 201f)
                quadTo(405f, 160f, 456f, 140f)
                quadTo(507f, 120f, 561f, 120f)
                quadTo(677f, 120f, 758.5f, 201.5f)
                quadTo(840f, 283f, 840f, 399f)
                quadTo(840f, 453f, 820f, 504f)
                quadTo(800f, 555f, 759f, 596f)
                lineTo(597f, 758f)
                quadTo(555f, 799f, 504.5f, 819.5f)
                quadTo(454f, 840f, 400f, 840f)
                close()
            }
        }.build()
        return _EraserSize5!!
    }

@Suppress("ObjectPropertyName")
private var _EraserSize5: ImageVector? = null
