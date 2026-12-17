package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SwipeUpAlt: ImageVector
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
                lineTo(361f, 283f)
                lineTo(319f, 241f)
                lineTo(480f, 80f)
                lineTo(641f, 241f)
                lineTo(599f, 283f)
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
