package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.PinchZoomIn: ImageVector
    get() {
        if (_PinchZoomIn != null) {
            return _PinchZoomIn!!
        }
        _PinchZoomIn = ImageVector.Builder(
            name = "PinchZoomIn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(54f, 484f)
                lineTo(26f, 456f)
                lineTo(156f, 325f)
                lineTo(55f, 325f)
                lineTo(55f, 285f)
                lineTo(225f, 285f)
                lineTo(225f, 455f)
                lineTo(185f, 455f)
                lineTo(185f, 354f)
                lineTo(54f, 484f)
                close()
                moveTo(284f, 226f)
                lineTo(284f, 56f)
                lineTo(324f, 56f)
                lineTo(324f, 157f)
                lineTo(455f, 26f)
                lineTo(484f, 55f)
                lineTo(353f, 186f)
                lineTo(454f, 186f)
                lineTo(454f, 226f)
                lineTo(284f, 226f)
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
        return _PinchZoomIn!!
    }

@Suppress("ObjectPropertyName")
private var _PinchZoomIn: ImageVector? = null
