package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Pinch: ImageVector
    get() {
        if (_Pinch != null) {
            return _Pinch!!
        }
        _Pinch = ImageVector.Builder(
            name = "Pinch",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(400f, 210f)
                lineTo(400f, 108f)
                lineTo(108f, 400f)
                lineTo(210f, 400f)
                lineTo(210f, 440f)
                lineTo(40f, 440f)
                lineTo(40f, 270f)
                lineTo(80f, 270f)
                lineTo(80f, 372f)
                lineTo(372f, 80f)
                lineTo(270f, 80f)
                lineTo(270f, 40f)
                lineTo(440f, 40f)
                lineTo(440f, 210f)
                lineTo(400f, 210f)
                close()
                moveTo(544f, 920f)
                lineTo(304f, 680f)
                lineTo(343f, 623f)
                lineTo(480f, 660f)
                lineTo(480f, 290f)
                lineTo(540f, 290f)
                lineTo(540f, 740f)
                lineTo(416f, 707f)
                lineTo(569f, 860f)
                lineTo(860f, 860f)
                lineTo(860f, 550f)
                lineTo(920f, 550f)
                lineTo(920f, 920f)
                lineTo(544f, 920f)
                close()
                moveTo(607f, 630f)
                lineTo(607f, 430f)
                lineTo(667f, 430f)
                lineTo(667f, 630f)
                lineTo(607f, 630f)
                close()
                moveTo(733f, 630f)
                lineTo(733f, 470f)
                lineTo(793f, 470f)
                lineTo(793f, 630f)
                lineTo(733f, 630f)
                close()
                moveTo(697f, 735f)
                close()
            }
        }.build()
        return _Pinch!!
    }

@Suppress("ObjectPropertyName")
private var _Pinch: ImageVector? = null
