package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MilitaryTech: ImageVector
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
                moveTo(280f, 80f)
                lineTo(680f, 80f)
                lineTo(680f, 413f)
                quadTo(680f, 436f, 668.5f, 455f)
                quadTo(657f, 474f, 637f, 486f)
                lineTo(496f, 568f)
                lineTo(522f, 665f)
                lineTo(656f, 665f)
                lineTo(547f, 746f)
                lineTo(589f, 880f)
                lineTo(480f, 799f)
                lineTo(370f, 880f)
                lineTo(412f, 746f)
                lineTo(303f, 665f)
                lineTo(438f, 665f)
                lineTo(463f, 568f)
                lineTo(323f, 486f)
                quadTo(303f, 474f, 291.5f, 455f)
                quadTo(280f, 436f, 280f, 413f)
                lineTo(280f, 80f)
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
