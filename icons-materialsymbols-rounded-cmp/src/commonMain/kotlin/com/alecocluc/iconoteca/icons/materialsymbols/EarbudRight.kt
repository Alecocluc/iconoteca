package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.EarbudRight: ImageVector
    get() {
        if (_EarbudRight != null) {
            return _EarbudRight!!
        }
        _EarbudRight = ImageVector.Builder(
            name = "EarbudRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(491f, 469f)
                lineTo(386f, 469f)
                lineTo(386f, 409f)
                lineTo(521f, 409f)
                quadTo(533.75f, 409f, 542.38f, 417.62f)
                quadTo(551f, 426.25f, 551f, 439f)
                lineTo(551f, 820f)
                lineTo(657f, 820f)
                lineTo(657f, 439f)
                quadTo(657f, 426.25f, 665.63f, 417.62f)
                quadTo(674.25f, 409f, 687f, 409f)
                lineTo(780f, 409f)
                lineTo(780f, 220f)
                lineTo(386f, 220f)
                lineTo(386f, 160f)
                lineTo(780f, 160f)
                quadTo(804f, 160f, 822f, 178f)
                quadTo(840f, 196f, 840f, 220f)
                lineTo(840f, 409f)
                quadTo(840f, 433f, 822f, 451f)
                quadTo(804f, 469f, 780f, 469f)
                lineTo(717f, 469f)
                lineTo(717f, 820f)
                quadTo(717f, 844f, 699f, 862f)
                quadTo(681f, 880f, 657f, 880f)
                lineTo(551f, 880f)
                quadTo(527f, 880f, 509f, 862f)
                quadTo(491f, 844f, 491f, 820f)
                lineTo(491f, 469f)
                close()
                moveTo(188.83f, 148.5f)
                quadTo(257.67f, 80f, 356f, 80f)
                quadTo(368.75f, 80f, 377.38f, 88.62f)
                quadTo(386f, 97.25f, 386f, 110f)
                lineTo(386f, 521f)
                quadTo(386f, 533.75f, 377.38f, 542.37f)
                quadTo(368.75f, 551f, 356f, 551f)
                quadTo(257.67f, 551f, 188.83f, 482.24f)
                quadTo(120f, 413.47f, 120f, 315.24f)
                quadTo(120f, 217f, 188.83f, 148.5f)
                close()
                moveTo(221.5f, 425.5f)
                quadTo(263f, 473f, 326f, 489f)
                lineTo(326f, 142f)
                quadTo(263f, 158f, 221.5f, 205f)
                quadTo(180f, 252f, 180f, 315f)
                quadTo(180f, 378f, 221.5f, 425.5f)
                close()
                moveTo(604f, 315f)
                close()
                moveTo(326f, 315f)
                close()
            }
        }.build()
        return _EarbudRight!!
    }

@Suppress("ObjectPropertyName")
private var _EarbudRight: ImageVector? = null
