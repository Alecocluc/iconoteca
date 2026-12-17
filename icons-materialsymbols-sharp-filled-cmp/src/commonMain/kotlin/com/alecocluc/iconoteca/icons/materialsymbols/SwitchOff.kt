package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.SwitchOff: ImageVector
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
                moveTo(481f, 797f)
                quadTo(489f, 797f, 495f, 790.93f)
                quadTo(501f, 784.86f, 501f, 776.77f)
                quadTo(501f, 768f, 495f, 762.5f)
                quadTo(489f, 757f, 481f, 757f)
                quadTo(472f, 757f, 466.5f, 762.67f)
                quadTo(461f, 768.33f, 461f, 777f)
                quadTo(461f, 785f, 466.5f, 791f)
                quadTo(472f, 797f, 481f, 797f)
                close()
                moveTo(481f, 202f)
                quadTo(489f, 202f, 495f, 195.93f)
                quadTo(501f, 189.86f, 501f, 181.77f)
                quadTo(501f, 173f, 495f, 167.5f)
                quadTo(489f, 162f, 481f, 162f)
                quadTo(472f, 162f, 466.5f, 167.67f)
                quadTo(461f, 173.33f, 461f, 182f)
                quadTo(461f, 190f, 466.5f, 196f)
                quadTo(472f, 202f, 481f, 202f)
                close()
            }
        }.build()
        return _SwitchOff!!
    }

@Suppress("ObjectPropertyName")
private var _SwitchOff: ImageVector? = null
