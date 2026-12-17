package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.PinchZoomOut: ImageVector
    get() {
        if (_PinchZoomOut != null) {
            return _PinchZoomOut!!
        }
        _PinchZoomOut = ImageVector.Builder(
            name = "PinchZoomOut",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 470f)
                lineTo(40f, 300f)
                lineTo(80f, 300f)
                lineTo(80f, 402f)
                lineTo(211f, 271f)
                lineTo(239f, 299f)
                lineTo(108f, 430f)
                lineTo(210f, 430f)
                lineTo(210f, 470f)
                lineTo(40f, 470f)
                close()
                moveTo(299f, 239f)
                lineTo(271f, 211f)
                lineTo(402f, 80f)
                lineTo(300f, 80f)
                lineTo(300f, 40f)
                lineTo(470f, 40f)
                lineTo(470f, 210f)
                lineTo(430f, 210f)
                lineTo(430f, 108f)
                lineTo(299f, 239f)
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
        return _PinchZoomOut!!
    }

@Suppress("ObjectPropertyName")
private var _PinchZoomOut: ImageVector? = null
