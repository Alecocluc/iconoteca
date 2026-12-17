package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CallMerge: ImageVector
    get() {
        if (_CallMerge != null) {
            return _CallMerge!!
        }
        _CallMerge = ImageVector.Builder(
            name = "CallMerge",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(242f, 757f)
                quadTo(242f, 745f, 251f, 736f)
                lineTo(448f, 539f)
                lineTo(448f, 236f)
                lineTo(347f, 337f)
                quadTo(338f, 346f, 326f, 345.5f)
                quadTo(314f, 345f, 305f, 336f)
                quadTo(296f, 327f, 296f, 314.5f)
                quadTo(296f, 302f, 305f, 293f)
                lineTo(457f, 141f)
                quadTo(462f, 136f, 467f, 134f)
                quadTo(472f, 132f, 478f, 132f)
                quadTo(484f, 132f, 489f, 134f)
                quadTo(494f, 136f, 499f, 141f)
                lineTo(652f, 294f)
                quadTo(661f, 303f, 661f, 315f)
                quadTo(661f, 327f, 652f, 336f)
                quadTo(643f, 345f, 630.5f, 345f)
                quadTo(618f, 345f, 609f, 336f)
                lineTo(508f, 236f)
                lineTo(508f, 539f)
                quadTo(508f, 551f, 503f, 562.5f)
                quadTo(498f, 574f, 490f, 582f)
                lineTo(293f, 779f)
                quadTo(284f, 788f, 272f, 787.5f)
                quadTo(260f, 787f, 251f, 778f)
                quadTo(242f, 769f, 242f, 757f)
                close()
                moveTo(703f, 778f)
                quadTo(694f, 787f, 681.5f, 787f)
                quadTo(669f, 787f, 660f, 778f)
                lineTo(540f, 659f)
                quadTo(531f, 650f, 531.5f, 638f)
                quadTo(532f, 626f, 541f, 617f)
                quadTo(550f, 608f, 562.5f, 608f)
                quadTo(575f, 608f, 584f, 617f)
                lineTo(703f, 736f)
                quadTo(712f, 745f, 712f, 757f)
                quadTo(712f, 769f, 703f, 778f)
                close()
            }
        }.build()
        return _CallMerge!!
    }

@Suppress("ObjectPropertyName")
private var _CallMerge: ImageVector? = null
