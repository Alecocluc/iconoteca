package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PageInfo: ImageVector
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
                moveTo(450f, 700f)
                lineTo(150f, 700f)
                quadTo(137.25f, 700f, 128.63f, 691.32f)
                quadTo(120f, 682.65f, 120f, 669.82f)
                quadTo(120f, 657f, 128.63f, 648.5f)
                quadTo(137.25f, 640f, 150f, 640f)
                lineTo(450f, 640f)
                quadTo(462.75f, 640f, 471.38f, 648.68f)
                quadTo(480f, 657.35f, 480f, 670.18f)
                quadTo(480f, 683f, 471.38f, 691.5f)
                quadTo(462.75f, 700f, 450f, 700f)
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
                moveTo(810f, 320f)
                lineTo(510f, 320f)
                quadTo(497.25f, 320f, 488.63f, 311.32f)
                quadTo(480f, 302.65f, 480f, 289.82f)
                quadTo(480f, 277f, 488.63f, 268.5f)
                quadTo(497.25f, 260f, 510f, 260f)
                lineTo(810f, 260f)
                quadTo(822.75f, 260f, 831.38f, 268.68f)
                quadTo(840f, 277.35f, 840f, 290.18f)
                quadTo(840f, 303f, 831.38f, 311.5f)
                quadTo(822.75f, 320f, 810f, 320f)
                close()
            }
        }.build()
        return _PageInfo!!
    }

@Suppress("ObjectPropertyName")
private var _PageInfo: ImageVector? = null
