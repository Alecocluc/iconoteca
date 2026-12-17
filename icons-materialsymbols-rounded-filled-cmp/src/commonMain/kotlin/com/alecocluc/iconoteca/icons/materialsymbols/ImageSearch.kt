package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ImageSearch: ImageVector
    get() {
        if (_ImageSearch != null) {
            return _ImageSearch!!
        }
        _ImageSearch = ImageVector.Builder(
            name = "ImageSearch",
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
                lineTo(416f, 120f)
                quadTo(432f, 120f, 440.5f, 133.5f)
                quadTo(449f, 147f, 442f, 162f)
                quadTo(434f, 182f, 430f, 203f)
                quadTo(426f, 224f, 426f, 246f)
                quadTo(426f, 342f, 491f, 407f)
                quadTo(556f, 472f, 652f, 472f)
                quadTo(675f, 472f, 694.5f, 468.5f)
                quadTo(714f, 465f, 731f, 458f)
                lineTo(822f, 550f)
                quadTo(830f, 558f, 835f, 569.5f)
                quadTo(840f, 581f, 840f, 593f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(854f, 496f)
                lineTo(742f, 385f)
                quadTo(721f, 399f, 700.5f, 405.5f)
                quadTo(680f, 412f, 652f, 412f)
                quadTo(582f, 412f, 534f, 364f)
                quadTo(486f, 316f, 486f, 246f)
                quadTo(486f, 176f, 534f, 128f)
                quadTo(582f, 80f, 652f, 80f)
                quadTo(722f, 80f, 770f, 128f)
                quadTo(818f, 176f, 818f, 246f)
                quadTo(818f, 274f, 810f, 299f)
                quadTo(802f, 324f, 788f, 345f)
                lineTo(897f, 454f)
                quadTo(906f, 463f, 906f, 475f)
                quadTo(906f, 487f, 897f, 496f)
                quadTo(888f, 505f, 875.5f, 505f)
                quadTo(863f, 505f, 854f, 496f)
                close()
                moveTo(652f, 352f)
                quadTo(698f, 352f, 728f, 322f)
                quadTo(758f, 292f, 758f, 246f)
                quadTo(758f, 200f, 728f, 170f)
                quadTo(698f, 140f, 652f, 140f)
                quadTo(606f, 140f, 576f, 170f)
                quadTo(546f, 200f, 546f, 246f)
                quadTo(546f, 292f, 576f, 322f)
                quadTo(606f, 352f, 652f, 352f)
                close()
                moveTo(447f, 658f)
                lineTo(372f, 556f)
                quadTo(365f, 547f, 354f, 547f)
                quadTo(343f, 547f, 336f, 556f)
                lineTo(256f, 659f)
                quadTo(250f, 667f, 254.5f, 675f)
                quadTo(259f, 683f, 268f, 683f)
                lineTo(694f, 683f)
                quadTo(703f, 683f, 707f, 675f)
                quadTo(711f, 667f, 706f, 659f)
                lineTo(577f, 488f)
                lineTo(447f, 658f)
                close()
            }
        }.build()
        return _ImageSearch!!
    }

@Suppress("ObjectPropertyName")
private var _ImageSearch: ImageVector? = null
