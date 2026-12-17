package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ImageSearch: ImageVector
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
                lineTo(463f, 120f)
                quadTo(444f, 148f, 435f, 180f)
                quadTo(426f, 212f, 426f, 246f)
                quadTo(426f, 342f, 491f, 407f)
                quadTo(556f, 472f, 652f, 472f)
                quadTo(675f, 472f, 694.5f, 468.5f)
                quadTo(714f, 465f, 731f, 458f)
                lineTo(840f, 568f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(875f, 518f)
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
                lineTo(918f, 475f)
                lineTo(875f, 518f)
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
                moveTo(237f, 683f)
                lineTo(724f, 683f)
                lineTo(577f, 488f)
                lineTo(447f, 658f)
                lineTo(354f, 532f)
                lineTo(237f, 683f)
                close()
            }
        }.build()
        return _ImageSearch!!
    }

@Suppress("ObjectPropertyName")
private var _ImageSearch: ImageVector? = null
