package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MilitaryTech: ImageVector
    get() {
        if (_MilitaryTech != null) {
            return _MilitaryTech!!
        }
        _MilitaryTech = ImageVector.Builder(
            name = "MilitaryTech",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 799f)
                lineTo(407f, 853f)
                quadTo(398f, 860f, 389.5f, 853.5f)
                quadTo(381f, 847f, 384f, 836f)
                lineTo(412f, 746f)
                lineTo(339f, 692f)
                quadTo(330f, 685f, 333.5f, 675f)
                quadTo(337f, 665f, 348f, 665f)
                lineTo(438f, 665f)
                lineTo(463f, 568f)
                lineTo(323f, 486f)
                quadTo(303f, 474f, 291.5f, 455f)
                quadTo(280f, 436f, 280f, 413f)
                lineTo(280f, 140f)
                quadTo(280f, 115f, 297.5f, 97.5f)
                quadTo(315f, 80f, 340f, 80f)
                lineTo(620f, 80f)
                quadTo(645f, 80f, 662.5f, 97.5f)
                quadTo(680f, 115f, 680f, 140f)
                lineTo(680f, 413f)
                quadTo(680f, 436f, 668.5f, 455f)
                quadTo(657f, 474f, 637f, 486f)
                lineTo(496f, 568f)
                lineTo(522f, 665f)
                lineTo(611f, 665f)
                quadTo(622f, 665f, 625.5f, 675f)
                quadTo(629f, 685f, 620f, 692f)
                lineTo(547f, 746f)
                lineTo(575f, 836f)
                quadTo(578f, 847f, 569.5f, 853f)
                quadTo(561f, 859f, 552f, 852f)
                lineTo(480f, 799f)
                close()
                moveTo(454f, 140f)
                lineTo(454f, 490f)
                lineTo(484f, 506f)
                lineTo(514f, 490f)
                lineTo(514f, 140f)
                lineTo(454f, 140f)
                close()
            }
        }.build()
        return _MilitaryTech!!
    }

@Suppress("ObjectPropertyName")
private var _MilitaryTech: ImageVector? = null
