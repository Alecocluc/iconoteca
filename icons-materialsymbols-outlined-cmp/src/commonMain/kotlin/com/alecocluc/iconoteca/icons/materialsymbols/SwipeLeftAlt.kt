package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SwipeLeftAlt: ImageVector
    get() {
        if (_SwipeLeftAlt != null) {
            return _SwipeLeftAlt!!
        }
        _SwipeLeftAlt = ImageVector.Builder(
            name = "SwipeLeftAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(600f, 680f)
                quadTo(518f, 680f, 466.5f, 629.5f)
                quadTo(415f, 579f, 401f, 510f)
                lineTo(194f, 510f)
                lineTo(283f, 599f)
                lineTo(241f, 641f)
                lineTo(80f, 480f)
                lineTo(241f, 319f)
                lineTo(283f, 361f)
                lineTo(194f, 450f)
                lineTo(401f, 450f)
                quadTo(415f, 381f, 466.5f, 330.5f)
                quadTo(518f, 280f, 600f, 280f)
                quadTo(683f, 280f, 741.5f, 338.5f)
                quadTo(800f, 397f, 800f, 480f)
                quadTo(800f, 563f, 741.5f, 621.5f)
                quadTo(683f, 680f, 600f, 680f)
                close()
                moveTo(699f, 579f)
                quadTo(740f, 538f, 740f, 480f)
                quadTo(740f, 422f, 699f, 381f)
                quadTo(658f, 340f, 600f, 340f)
                quadTo(542f, 340f, 501f, 381f)
                quadTo(460f, 422f, 460f, 480f)
                quadTo(460f, 538f, 501f, 579f)
                quadTo(542f, 620f, 600f, 620f)
                quadTo(658f, 620f, 699f, 579f)
                close()
                moveTo(600f, 480f)
                close()
            }
        }.build()
        return _SwipeLeftAlt!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeLeftAlt: ImageVector? = null
