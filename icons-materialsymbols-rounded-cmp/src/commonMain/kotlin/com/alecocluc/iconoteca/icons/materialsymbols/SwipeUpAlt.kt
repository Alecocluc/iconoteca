package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SwipeUpAlt: ImageVector
    get() {
        if (_SwipeUpAlt != null) {
            return _SwipeUpAlt!!
        }
        _SwipeUpAlt = ImageVector.Builder(
            name = "SwipeUpAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(338.5f, 741.5f)
                quadTo(280f, 683f, 280f, 600f)
                quadTo(280f, 518f, 330.5f, 466.5f)
                quadTo(381f, 415f, 450f, 401f)
                lineTo(450f, 194f)
                lineTo(382f, 262f)
                quadTo(373f, 271f, 361f, 271f)
                quadTo(349f, 271f, 340f, 262f)
                quadTo(331f, 253f, 331f, 241f)
                quadTo(331f, 229f, 340f, 220f)
                lineTo(459f, 101f)
                quadTo(464f, 96f, 469f, 94f)
                quadTo(474f, 92f, 480f, 92f)
                quadTo(486f, 92f, 491f, 94f)
                quadTo(496f, 96f, 501f, 101f)
                lineTo(620f, 220f)
                quadTo(629f, 229f, 629f, 241f)
                quadTo(629f, 253f, 620f, 262f)
                quadTo(611f, 271f, 599f, 271f)
                quadTo(587f, 271f, 578f, 262f)
                lineTo(510f, 194f)
                lineTo(510f, 401f)
                quadTo(579f, 415f, 629.5f, 466.5f)
                quadTo(680f, 518f, 680f, 600f)
                quadTo(680f, 683f, 621.5f, 741.5f)
                quadTo(563f, 800f, 480f, 800f)
                quadTo(397f, 800f, 338.5f, 741.5f)
                close()
                moveTo(579f, 699f)
                quadTo(620f, 658f, 620f, 600f)
                quadTo(620f, 542f, 579f, 501f)
                quadTo(538f, 460f, 480f, 460f)
                quadTo(422f, 460f, 381f, 501f)
                quadTo(340f, 542f, 340f, 600f)
                quadTo(340f, 658f, 381f, 699f)
                quadTo(422f, 740f, 480f, 740f)
                quadTo(538f, 740f, 579f, 699f)
                close()
                moveTo(480f, 600f)
                close()
            }
        }.build()
        return _SwipeUpAlt!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeUpAlt: ImageVector? = null
