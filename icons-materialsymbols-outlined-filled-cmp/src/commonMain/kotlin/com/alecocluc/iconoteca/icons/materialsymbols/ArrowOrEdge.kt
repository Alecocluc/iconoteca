package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ArrowOrEdge: ImageVector
    get() {
        if (_ArrowOrEdge != null) {
            return _ArrowOrEdge!!
        }
        _ArrowOrEdge = ImageVector.Builder(
            name = "ArrowOrEdge",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(300f, 840f)
                lineTo(154f, 694f)
                lineTo(196f, 651f)
                lineTo(270f, 725f)
                lineTo(270f, 440f)
                lineTo(100f, 440f)
                quadTo(75.25f, 440f, 57.63f, 422.37f)
                quadTo(40f, 404.75f, 40f, 380f)
                lineTo(40f, 120f)
                lineTo(100f, 120f)
                lineTo(100f, 380f)
                lineTo(270f, 380f)
                quadTo(294.75f, 380f, 312.38f, 397.62f)
                quadTo(330f, 415.25f, 330f, 440f)
                lineTo(330f, 725f)
                lineTo(404f, 652f)
                lineTo(446f, 694f)
                lineTo(300f, 840f)
                close()
                moveTo(659f, 840f)
                lineTo(513f, 694f)
                lineTo(555f, 651f)
                lineTo(629f, 725f)
                lineTo(629f, 440f)
                quadTo(629f, 415.25f, 646.63f, 397.62f)
                quadTo(664.25f, 380f, 689f, 380f)
                lineTo(860f, 380f)
                lineTo(860f, 120f)
                lineTo(920f, 120f)
                lineTo(920f, 380f)
                quadTo(920f, 404.75f, 902.38f, 422.37f)
                quadTo(884.75f, 440f, 860f, 440f)
                lineTo(689f, 440f)
                lineTo(689f, 725f)
                lineTo(763f, 652f)
                lineTo(805f, 694f)
                lineTo(659f, 840f)
                close()
            }
        }.build()
        return _ArrowOrEdge!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowOrEdge: ImageVector? = null
