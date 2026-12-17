package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ArrowOrEdge: ImageVector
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
                lineTo(40f, 440f)
                lineTo(40f, 120f)
                lineTo(100f, 120f)
                lineTo(100f, 380f)
                lineTo(330f, 380f)
                lineTo(330f, 725f)
                lineTo(404f, 652f)
                lineTo(446f, 694f)
                lineTo(300f, 840f)
                close()
                moveTo(659f, 840f)
                lineTo(513f, 694f)
                lineTo(555f, 651f)
                lineTo(629f, 725f)
                lineTo(629f, 380f)
                lineTo(860f, 380f)
                lineTo(860f, 120f)
                lineTo(920f, 120f)
                lineTo(920f, 440f)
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
