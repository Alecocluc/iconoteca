package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.InkPen: ImageVector
    get() {
        if (_InkPen != null) {
            return _InkPen!!
        }
        _InkPen = ImageVector.Builder(
            name = "InkPen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(585f, 499f)
                lineTo(461f, 375f)
                lineTo(616f, 220f)
                lineTo(586f, 190f)
                lineTo(352f, 424f)
                lineTo(309f, 381f)
                lineTo(537f, 153f)
                quadTo(562f, 128f, 586.5f, 127.5f)
                quadTo(611f, 127f, 637f, 153f)
                lineTo(660f, 176f)
                lineTo(705f, 131f)
                quadTo(716f, 120f, 730f, 120f)
                quadTo(744f, 120f, 755f, 131f)
                lineTo(828f, 204f)
                quadTo(839f, 215f, 839f, 230f)
                quadTo(839f, 245f, 828f, 256f)
                lineTo(585f, 499f)
                close()
                moveTo(244f, 840f)
                lineTo(120f, 840f)
                lineTo(120f, 716f)
                lineTo(418f, 418f)
                lineTo(542f, 542f)
                lineTo(244f, 840f)
                close()
            }
        }.build()
        return _InkPen!!
    }

@Suppress("ObjectPropertyName")
private var _InkPen: ImageVector? = null
