package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.EarbudRight: ImageVector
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
                moveTo(486f, 820f)
                lineTo(486f, 190f)
                quadTo(486f, 177f, 494.5f, 168.5f)
                quadTo(503f, 160f, 516f, 160f)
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
                lineTo(546f, 880f)
                quadTo(522f, 880f, 504f, 862f)
                quadTo(486f, 844f, 486f, 820f)
                close()
                moveTo(120f, 315f)
                quadTo(120f, 217f, 189f, 148.5f)
                quadTo(258f, 80f, 356f, 80f)
                quadTo(369f, 80f, 377.5f, 88.5f)
                quadTo(386f, 97f, 386f, 110f)
                lineTo(386f, 521f)
                quadTo(386f, 534f, 377.5f, 542.5f)
                quadTo(369f, 551f, 356f, 551f)
                quadTo(258f, 551f, 189f, 482f)
                quadTo(120f, 413f, 120f, 315f)
                close()
            }
        }.build()
        return _EarbudRight!!
    }

@Suppress("ObjectPropertyName")
private var _EarbudRight: ImageVector? = null
