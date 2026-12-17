package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ArrowAndEdge: ImageVector
    get() {
        if (_ArrowAndEdge != null) {
            return _ArrowAndEdge!!
        }
        _ArrowAndEdge = ImageVector.Builder(
            name = "ArrowAndEdge",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 840f)
                lineTo(334f, 694f)
                lineTo(376f, 651f)
                lineTo(450f, 725f)
                lineTo(450f, 500f)
                quadTo(450f, 475f, 432.5f, 457.5f)
                quadTo(415f, 440f, 390f, 440f)
                lineTo(40f, 440f)
                lineTo(40f, 120f)
                lineTo(100f, 120f)
                lineTo(100f, 380f)
                lineTo(390f, 380f)
                quadTo(417f, 380f, 440f, 391f)
                quadTo(463f, 402f, 480f, 421f)
                quadTo(497f, 402f, 520f, 391f)
                quadTo(543f, 380f, 570f, 380f)
                lineTo(860f, 380f)
                lineTo(860f, 120f)
                lineTo(920f, 120f)
                lineTo(920f, 440f)
                lineTo(570f, 440f)
                quadTo(545f, 440f, 527.5f, 457.5f)
                quadTo(510f, 475f, 510f, 500f)
                lineTo(510f, 725f)
                lineTo(584f, 652f)
                lineTo(626f, 694f)
                lineTo(480f, 840f)
                close()
            }
        }.build()
        return _ArrowAndEdge!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowAndEdge: ImageVector? = null
