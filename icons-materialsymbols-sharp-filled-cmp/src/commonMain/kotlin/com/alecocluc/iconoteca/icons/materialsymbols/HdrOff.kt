package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.HdrOff: ImageVector
    get() {
        if (_HdrOff != null) {
            return _HdrOff!!
        }
        _HdrOff = ImageVector.Builder(
            name = "HdrOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(818f, 903f)
                lineTo(70f, 155f)
                lineTo(113f, 112f)
                lineTo(861f, 860f)
                lineTo(818f, 903f)
                close()
                moveTo(787f, 600f)
                lineTo(756f, 519f)
                lineTo(684f, 519f)
                lineTo(684f, 598f)
                lineTo(636f, 550f)
                lineTo(636f, 360f)
                lineTo(818f, 360f)
                lineTo(840f, 382f)
                lineTo(840f, 490f)
                lineTo(818f, 513f)
                lineTo(801f, 513f)
                lineTo(836f, 600f)
                lineTo(787f, 600f)
                close()
                moveTo(684f, 471f)
                lineTo(792f, 471f)
                lineTo(792f, 408f)
                lineTo(684f, 408f)
                lineTo(684f, 471f)
                close()
                moveTo(582f, 496f)
                lineTo(446f, 360f)
                lineTo(560f, 360f)
                lineTo(582f, 382f)
                lineTo(582f, 496f)
                close()
                moveTo(120f, 600f)
                lineTo(120f, 360f)
                lineTo(168f, 360f)
                lineTo(168f, 449f)
                lineTo(266f, 449f)
                lineTo(266f, 360f)
                lineTo(314f, 360f)
                lineTo(314f, 600f)
                lineTo(266f, 600f)
                lineTo(266f, 497f)
                lineTo(168f, 497f)
                lineTo(168f, 600f)
                lineTo(120f, 600f)
                close()
                moveTo(378f, 432f)
                lineTo(426f, 480f)
                lineTo(426f, 552f)
                lineTo(498f, 552f)
                lineTo(546f, 600f)
                lineTo(378f, 600f)
                lineTo(378f, 432f)
                close()
            }
        }.build()
        return _HdrOff!!
    }

@Suppress("ObjectPropertyName")
private var _HdrOff: ImageVector? = null
