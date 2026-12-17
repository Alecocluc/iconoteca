package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MoonStars: ImageVector
    get() {
        if (_MoonStars != null) {
            return _MoonStars!!
        }
        _MoonStars = ImageVector.Builder(
            name = "MoonStars",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(483f, 880f)
                quadTo(399f, 880f, 325.5f, 848f)
                quadTo(252f, 816f, 197.5f, 761.5f)
                quadTo(143f, 707f, 111f, 633.5f)
                quadTo(79f, 560f, 79f, 476f)
                quadTo(79f, 347f, 153.5f, 242f)
                quadTo(228f, 137f, 351f, 95f)
                quadTo(362f, 91f, 372.5f, 93f)
                quadTo(383f, 95f, 391f, 101f)
                quadTo(397f, 106f, 400.5f, 116f)
                quadTo(404f, 126f, 403f, 140f)
                quadTo(400f, 225f, 430f, 301.5f)
                quadTo(460f, 378f, 520f, 438f)
                quadTo(580f, 498f, 657f, 528.5f)
                quadTo(734f, 559f, 819f, 556f)
                quadTo(833f, 555f, 842.5f, 558.5f)
                quadTo(852f, 562f, 858f, 569f)
                quadTo(864f, 577f, 866f, 587f)
                quadTo(868f, 597f, 864f, 608f)
                quadTo(822f, 730f, 717.5f, 805f)
                quadTo(613f, 880f, 483f, 880f)
                close()
                moveTo(593f, 271f)
                lineTo(530f, 207f)
                quadTo(521f, 198f, 521f, 186f)
                quadTo(521f, 174f, 530f, 165f)
                lineTo(593f, 101f)
                quadTo(602f, 92f, 614f, 92f)
                quadTo(626f, 92f, 635f, 101f)
                lineTo(699f, 165f)
                quadTo(708f, 174f, 708f, 186f)
                quadTo(708f, 198f, 699f, 207f)
                lineTo(635f, 271f)
                quadTo(626f, 280f, 614f, 280f)
                quadTo(602f, 280f, 593f, 271f)
                close()
                moveTo(793f, 391f)
                lineTo(769f, 367f)
                quadTo(760f, 358f, 760f, 346f)
                quadTo(760f, 334f, 769f, 325f)
                lineTo(793f, 301f)
                quadTo(802f, 292f, 814f, 292f)
                quadTo(826f, 292f, 835f, 301f)
                lineTo(859f, 325f)
                quadTo(868f, 334f, 868f, 346f)
                quadTo(868f, 358f, 859f, 367f)
                lineTo(835f, 391f)
                quadTo(826f, 400f, 814f, 400f)
                quadTo(802f, 400f, 793f, 391f)
                close()
            }
        }.build()
        return _MoonStars!!
    }

@Suppress("ObjectPropertyName")
private var _MoonStars: ImageVector? = null
