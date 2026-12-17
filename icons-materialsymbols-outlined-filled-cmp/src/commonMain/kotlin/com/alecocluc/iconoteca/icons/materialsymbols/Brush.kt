package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Brush: ImageVector
    get() {
        if (_Brush != null) {
            return _Brush!!
        }
        _Brush = ImageVector.Builder(
            name = "Brush",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(215f, 843f)
                quadTo(181f, 843f, 148f, 831.5f)
                quadTo(115f, 820f, 90f, 794f)
                quadTo(125f, 782f, 140f, 759f)
                quadTo(155f, 736f, 155f, 697f)
                quadTo(155f, 653f, 185.5f, 622.5f)
                quadTo(216f, 592f, 260f, 592f)
                quadTo(304f, 592f, 334.5f, 622.5f)
                quadTo(365f, 653f, 365f, 697f)
                quadTo(365f, 761f, 321.5f, 802f)
                quadTo(278f, 843f, 215f, 843f)
                close()
                moveTo(445f, 606f)
                lineTo(355f, 511f)
                lineTo(731f, 135f)
                quadTo(745f, 121f, 762f, 120.5f)
                quadTo(779f, 120f, 794f, 135f)
                lineTo(823f, 164f)
                quadTo(838f, 179f, 837.5f, 196.5f)
                quadTo(837f, 214f, 823f, 228f)
                lineTo(445f, 606f)
                close()
            }
        }.build()
        return _Brush!!
    }

@Suppress("ObjectPropertyName")
private var _Brush: ImageVector? = null
