package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PageInfo: ImageVector
    get() {
        if (_PageInfo != null) {
            return _PageInfo!!
        }
        _PageInfo = ImageVector.Builder(
            name = "PageInfo",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(603.5f, 776.5f)
                quadTo(560f, 733f, 560f, 670f)
                quadTo(560f, 607f, 603.5f, 563.5f)
                quadTo(647f, 520f, 710f, 520f)
                quadTo(773f, 520f, 816.5f, 563.5f)
                quadTo(860f, 607f, 860f, 670f)
                quadTo(860f, 733f, 816.5f, 776.5f)
                quadTo(773f, 820f, 710f, 820f)
                quadTo(647f, 820f, 603.5f, 776.5f)
                close()
                moveTo(120f, 700f)
                lineTo(120f, 640f)
                lineTo(480f, 640f)
                lineTo(480f, 700f)
                lineTo(120f, 700f)
                close()
                moveTo(143.5f, 396.5f)
                quadTo(100f, 353f, 100f, 290f)
                quadTo(100f, 227f, 143.5f, 183.5f)
                quadTo(187f, 140f, 250f, 140f)
                quadTo(313f, 140f, 356.5f, 183.5f)
                quadTo(400f, 227f, 400f, 290f)
                quadTo(400f, 353f, 356.5f, 396.5f)
                quadTo(313f, 440f, 250f, 440f)
                quadTo(187f, 440f, 143.5f, 396.5f)
                close()
                moveTo(480f, 320f)
                lineTo(480f, 260f)
                lineTo(840f, 260f)
                lineTo(840f, 320f)
                lineTo(480f, 320f)
                close()
            }
        }.build()
        return _PageInfo!!
    }

@Suppress("ObjectPropertyName")
private var _PageInfo: ImageVector? = null
