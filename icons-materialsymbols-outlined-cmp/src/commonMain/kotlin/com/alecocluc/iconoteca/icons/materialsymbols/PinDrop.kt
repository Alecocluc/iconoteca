package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PinDrop: ImageVector
    get() {
        if (_PinDrop != null) {
            return _PinDrop!!
        }
        _PinDrop = ImageVector.Builder(
            name = "PinDrop",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 684f)
                quadTo(589f, 601f, 644.5f, 514.5f)
                quadTo(700f, 428f, 700f, 360f)
                quadTo(700f, 263f, 638.5f, 201.5f)
                quadTo(577f, 140f, 480f, 140f)
                quadTo(383f, 140f, 321.5f, 201.5f)
                quadTo(260f, 263f, 260f, 360f)
                quadTo(260f, 427f, 315.5f, 513.5f)
                quadTo(371f, 600f, 480f, 684f)
                close()
                moveTo(480f, 760f)
                quadTo(338f, 657f, 269f, 554f)
                quadTo(200f, 451f, 200f, 360f)
                quadTo(200f, 237f, 278.5f, 158.5f)
                quadTo(357f, 80f, 480f, 80f)
                quadTo(603f, 80f, 681.5f, 158.5f)
                quadTo(760f, 237f, 760f, 360f)
                quadTo(760f, 451f, 691f, 554f)
                quadTo(622f, 657f, 480f, 760f)
                close()
                moveTo(479f, 440f)
                quadTo(513f, 440f, 536.5f, 416.5f)
                quadTo(560f, 393f, 560f, 360f)
                quadTo(560f, 327f, 536.5f, 303.5f)
                quadTo(513f, 280f, 479f, 280f)
                quadTo(446f, 280f, 423f, 303.5f)
                quadTo(400f, 327f, 400f, 360f)
                quadTo(400f, 393f, 423f, 416.5f)
                quadTo(446f, 440f, 479f, 440f)
                close()
                moveTo(200f, 880f)
                lineTo(200f, 820f)
                lineTo(760f, 820f)
                lineTo(760f, 880f)
                lineTo(200f, 880f)
                close()
                moveTo(480f, 360f)
                close()
            }
        }.build()
        return _PinDrop!!
    }

@Suppress("ObjectPropertyName")
private var _PinDrop: ImageVector? = null
