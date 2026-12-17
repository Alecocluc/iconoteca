package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SwitchOff: ImageVector
    get() {
        if (_SwitchOff != null) {
            return _SwitchOff!!
        }
        _SwitchOff = ImageVector.Builder(
            name = "SwitchOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 880f)
                lineTo(160f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
                moveTo(326f, 674f)
                lineTo(635f, 674f)
                lineTo(635f, 285f)
                lineTo(326f, 285f)
                lineTo(326f, 674f)
                close()
                moveTo(575f, 345f)
                lineTo(575f, 532f)
                lineTo(386f, 532f)
                lineTo(386f, 345f)
                lineTo(575f, 345f)
                close()
                moveTo(481f, 767f)
                quadTo(489f, 767f, 495f, 760.93f)
                quadTo(501f, 754.86f, 501f, 746.77f)
                quadTo(501f, 738f, 495f, 732.5f)
                quadTo(489f, 727f, 481f, 727f)
                quadTo(472f, 727f, 466.5f, 732.67f)
                quadTo(461f, 738.33f, 461f, 747f)
                quadTo(461f, 755f, 466.5f, 761f)
                quadTo(472f, 767f, 481f, 767f)
                close()
                moveTo(481f, 232f)
                quadTo(489f, 232f, 495f, 225.93f)
                quadTo(501f, 219.86f, 501f, 211.77f)
                quadTo(501f, 203f, 495f, 197.5f)
                quadTo(489f, 192f, 481f, 192f)
                quadTo(472f, 192f, 466.5f, 197.67f)
                quadTo(461f, 203.33f, 461f, 212f)
                quadTo(461f, 220f, 466.5f, 226f)
                quadTo(472f, 232f, 481f, 232f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _SwitchOff!!
    }

@Suppress("ObjectPropertyName")
private var _SwitchOff: ImageVector? = null
