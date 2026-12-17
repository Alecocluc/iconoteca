package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MusicCast: ImageVector
    get() {
        if (_MusicCast != null) {
            return _MusicCast!!
        }
        _MusicCast = ImageVector.Builder(
            name = "MusicCast",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(425f, 757f)
                quadTo(383f, 715f, 383f, 652f)
                quadTo(383f, 589f, 425f, 547f)
                quadTo(467f, 505f, 530f, 505f)
                quadTo(556f, 505f, 576.5f, 512.5f)
                quadTo(597f, 520f, 617f, 534f)
                lineTo(617f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 270f)
                lineTo(677f, 270f)
                lineTo(677f, 652f)
                quadTo(677f, 715f, 635f, 757f)
                quadTo(593f, 799f, 530f, 799f)
                quadTo(467f, 799f, 425f, 757f)
                close()
                moveTo(80f, 652f)
                quadTo(80f, 554f, 114f, 471.5f)
                quadTo(148f, 389f, 208f, 329f)
                quadTo(268f, 269f, 350.5f, 235.5f)
                quadTo(433f, 202f, 530f, 202f)
                lineTo(530f, 262f)
                quadTo(445f, 262f, 373.5f, 291f)
                quadTo(302f, 320f, 250f, 372f)
                quadTo(198f, 424f, 169f, 495.5f)
                quadTo(140f, 567f, 140f, 652f)
                lineTo(80f, 652f)
                close()
                moveTo(200f, 652f)
                quadTo(200f, 579f, 224.5f, 518f)
                quadTo(249f, 457f, 292.5f, 413.5f)
                quadTo(336f, 370f, 396.5f, 346f)
                quadTo(457f, 322f, 530f, 322f)
                lineTo(530f, 382f)
                quadTo(407f, 382f, 333.5f, 455f)
                quadTo(260f, 528f, 260f, 652f)
                lineTo(200f, 652f)
                close()
            }
        }.build()
        return _MusicCast!!
    }

@Suppress("ObjectPropertyName")
private var _MusicCast: ImageVector? = null
