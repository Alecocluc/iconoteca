package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Brush: ImageVector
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
                quadTo(181.17f, 843f, 148.08f, 831.5f)
                quadTo(115f, 820f, 90f, 794f)
                quadTo(125f, 782f, 140f, 759f)
                quadTo(155f, 736f, 155f, 697f)
                quadTo(155f, 653.25f, 185.68f, 622.62f)
                quadTo(216.35f, 592f, 260.18f, 592f)
                quadTo(304f, 592f, 334.5f, 622.62f)
                quadTo(365f, 653.25f, 365f, 697f)
                quadTo(365f, 761f, 321.5f, 802f)
                quadTo(278f, 843f, 215f, 843f)
                close()
                moveTo(215f, 783f)
                quadTo(250f, 783f, 277.5f, 758f)
                quadTo(305f, 733f, 305f, 697f)
                quadTo(305f, 677f, 292.5f, 664.5f)
                quadTo(280f, 652f, 260f, 652f)
                quadTo(240f, 652f, 227.5f, 664.5f)
                quadTo(215f, 677f, 215f, 697f)
                quadTo(215f, 736f, 206.5f, 754.5f)
                quadTo(198f, 773f, 175f, 777f)
                quadTo(181f, 778f, 195f, 780.5f)
                quadTo(209f, 783f, 215f, 783f)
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
                moveTo(260f, 697f)
                close()
            }
        }.build()
        return _Brush!!
    }

@Suppress("ObjectPropertyName")
private var _Brush: ImageVector? = null
