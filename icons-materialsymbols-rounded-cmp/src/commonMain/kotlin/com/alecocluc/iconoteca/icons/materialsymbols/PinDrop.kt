package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PinDrop: ImageVector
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
                moveTo(462f, 743f)
                quadTo(453f, 740f, 445f, 734f)
                quadTo(320f, 637f, 260f, 541.5f)
                quadTo(200f, 446f, 200f, 360f)
                quadTo(200f, 237f, 278.5f, 158.5f)
                quadTo(357f, 80f, 480f, 80f)
                quadTo(603f, 80f, 681.5f, 158.5f)
                quadTo(760f, 237f, 760f, 360f)
                quadTo(760f, 446f, 700f, 541.5f)
                quadTo(640f, 637f, 515f, 734f)
                quadTo(507f, 740f, 498f, 743f)
                quadTo(489f, 746f, 480f, 746f)
                quadTo(471f, 746f, 462f, 743f)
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
                moveTo(230f, 880f)
                quadTo(217f, 880f, 208.5f, 871.5f)
                quadTo(200f, 863f, 200f, 850f)
                quadTo(200f, 837f, 208.5f, 828.5f)
                quadTo(217f, 820f, 230f, 820f)
                lineTo(730f, 820f)
                quadTo(743f, 820f, 751.5f, 828.5f)
                quadTo(760f, 837f, 760f, 850f)
                quadTo(760f, 863f, 751.5f, 871.5f)
                quadTo(743f, 880f, 730f, 880f)
                lineTo(230f, 880f)
                close()
                moveTo(480f, 360f)
                close()
            }
        }.build()
        return _PinDrop!!
    }

@Suppress("ObjectPropertyName")
private var _PinDrop: ImageVector? = null
