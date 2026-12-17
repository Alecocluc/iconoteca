package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ContrastSquare: ImageVector
    get() {
        if (_ContrastSquare != null) {
            return _ContrastSquare!!
        }
        _ContrastSquare = ImageVector.Builder(
            name = "ContrastSquare",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(300f, 350f)
                lineTo(300f, 401f)
                quadTo(300f, 411.83f, 307.12f, 418.92f)
                quadTo(314.23f, 426f, 325.12f, 426f)
                quadTo(336f, 426f, 343f, 418.92f)
                quadTo(350f, 411.83f, 350f, 401f)
                lineTo(350f, 350f)
                lineTo(401f, 350f)
                quadTo(411.83f, 350f, 418.92f, 342.88f)
                quadTo(426f, 335.77f, 426f, 324.88f)
                quadTo(426f, 314f, 418.92f, 307f)
                quadTo(411.83f, 300f, 401f, 300f)
                lineTo(350f, 300f)
                lineTo(350f, 249f)
                quadTo(350f, 238.17f, 342.88f, 231.08f)
                quadTo(335.77f, 224f, 324.88f, 224f)
                quadTo(314f, 224f, 307f, 231.08f)
                quadTo(300f, 238.17f, 300f, 249f)
                lineTo(300f, 300f)
                lineTo(249f, 300f)
                quadTo(238.17f, 300f, 231.08f, 307.12f)
                quadTo(224f, 314.23f, 224f, 325.12f)
                quadTo(224f, 336f, 231.08f, 343f)
                quadTo(238.17f, 350f, 249f, 350f)
                lineTo(300f, 350f)
                close()
                moveTo(695f, 650f)
                lineTo(519f, 650f)
                quadTo(508.17f, 650f, 501.08f, 642.88f)
                quadTo(494f, 635.77f, 494f, 624.88f)
                quadTo(494f, 614f, 501.08f, 607f)
                quadTo(508.17f, 600f, 519f, 600f)
                lineTo(695f, 600f)
                quadTo(705.83f, 600f, 712.92f, 607.12f)
                quadTo(720f, 614.23f, 720f, 625.12f)
                quadTo(720f, 636f, 712.92f, 643f)
                quadTo(705.83f, 650f, 695f, 650f)
                close()
            }
        }.build()
        return _ContrastSquare!!
    }

@Suppress("ObjectPropertyName")
private var _ContrastSquare: ImageVector? = null
