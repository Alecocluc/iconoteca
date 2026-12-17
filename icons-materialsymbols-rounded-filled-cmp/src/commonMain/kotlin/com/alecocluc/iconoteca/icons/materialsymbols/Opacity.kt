package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Opacity: ImageVector
    get() {
        if (_Opacity != null) {
            return _Opacity!!
        }
        _Opacity = ImageVector.Builder(
            name = "Opacity",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(253.5f, 749.5f)
                quadTo(160f, 659f, 160f, 526f)
                quadTo(160f, 460f, 185.5f, 403f)
                quadTo(211f, 346f, 255f, 302f)
                lineTo(448f, 111f)
                quadTo(455f, 104f, 463.5f, 101f)
                quadTo(472f, 98f, 480f, 98f)
                quadTo(488f, 98f, 496.5f, 101f)
                quadTo(505f, 104f, 512f, 111f)
                lineTo(705f, 302f)
                quadTo(749f, 346f, 774.5f, 403f)
                quadTo(800f, 460f, 800f, 526f)
                quadTo(800f, 659f, 706.5f, 749.5f)
                quadTo(613f, 840f, 480f, 840f)
                quadTo(347f, 840f, 253.5f, 749.5f)
                close()
                moveTo(223f, 560f)
                lineTo(737f, 560f)
                quadTo(750f, 491f, 722f, 433f)
                quadTo(694f, 375f, 666f, 348f)
                lineTo(480f, 165f)
                lineTo(294f, 348f)
                quadTo(266f, 375f, 238f, 433f)
                quadTo(210f, 491f, 223f, 560f)
                close()
            }
        }.build()
        return _Opacity!!
    }

@Suppress("ObjectPropertyName")
private var _Opacity: ImageVector? = null
