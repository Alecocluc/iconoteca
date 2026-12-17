package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MilitaryTech: ImageVector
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
                quadTo(680f, 436f, 668.68f, 455.15f)
                quadTo(657.37f, 474.3f, 637f, 486f)
                lineTo(496f, 568f)
                lineTo(522f, 665f)
                lineTo(656f, 665f)
                lineTo(547f, 746f)
                lineTo(589f, 880f)
                lineTo(480f, 799f)
                lineTo(370f, 880f)
                lineTo(412f, 746f)
                lineTo(303f, 665f)
                lineTo(438.11f, 665f)
                lineTo(463f, 568f)
                lineTo(323f, 486f)
                quadTo(302.63f, 474.3f, 291.32f, 455.15f)
                quadTo(280f, 436f, 280f, 413f)
                lineTo(280f, 80f)
                close()
                moveTo(340f, 140f)
                lineTo(340f, 413f)
                quadTo(340f, 420f, 344.5f, 426f)
                quadTo(349f, 432f, 358f, 437f)
                lineTo(454f, 490f)
                lineTo(454f, 140f)
                lineTo(340f, 140f)
                close()
                moveTo(620f, 140f)
                lineTo(514f, 140f)
                lineTo(514f, 490f)
                lineTo(602f, 437f)
                quadTo(611f, 432f, 615.5f, 426f)
                quadTo(620f, 420f, 620f, 413f)
                lineTo(620f, 140f)
                close()
                moveTo(484f, 323f)
                close()
                moveTo(454f, 315f)
                close()
                moveTo(514f, 315f)
                close()
            }
        }.build()
        return _MilitaryTech!!
    }

@Suppress("ObjectPropertyName")
private var _MilitaryTech: ImageVector? = null
