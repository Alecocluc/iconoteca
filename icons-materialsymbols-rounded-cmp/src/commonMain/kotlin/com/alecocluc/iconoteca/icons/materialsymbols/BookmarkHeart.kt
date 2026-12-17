package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BookmarkHeart: ImageVector
    get() {
        if (_BookmarkHeart != null) {
            return _BookmarkHeart!!
        }
        _BookmarkHeart = ImageVector.Builder(
            name = "BookmarkHeart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 312f)
                quadTo(468f, 297f, 449f, 288.5f)
                quadTo(430f, 280f, 408f, 280f)
                quadTo(372f, 280f, 346f, 306f)
                quadTo(320f, 332f, 320f, 368f)
                quadTo(320f, 387f, 325.5f, 403f)
                quadTo(331f, 419f, 348f, 441f)
                quadTo(363f, 461f, 389.5f, 487f)
                quadTo(416f, 513f, 458f, 552f)
                quadTo(463f, 557f, 468.56f, 558.5f)
                quadTo(474.13f, 560f, 480.06f, 560f)
                quadTo(486f, 560f, 491.5f, 558.5f)
                quadTo(497f, 557f, 502f, 552f)
                quadTo(544f, 514f, 570.17f, 488.06f)
                quadTo(596.34f, 462.12f, 611f, 442f)
                quadTo(628f, 420f, 634f, 403.5f)
                quadTo(640f, 387f, 640f, 368f)
                quadTo(640f, 332f, 614f, 306f)
                quadTo(588f, 280f, 552f, 280f)
                quadTo(531f, 280f, 511.5f, 288.5f)
                quadTo(492f, 297f, 480f, 312f)
                close()
                moveTo(480f, 720f)
                lineTo(284f, 804f)
                quadTo(254f, 817f, 227f, 799.24f)
                quadTo(200f, 781.49f, 200f, 749f)
                lineTo(200f, 175f)
                quadTo(200f, 151f, 218f, 133f)
                quadTo(236f, 115f, 260f, 115f)
                lineTo(700f, 115f)
                quadTo(724f, 115f, 742f, 133f)
                quadTo(760f, 151f, 760f, 175f)
                lineTo(760f, 749f)
                quadTo(760f, 781.49f, 733f, 799.24f)
                quadTo(706f, 817f, 676f, 804f)
                lineTo(480f, 720f)
                close()
                moveTo(480f, 656f)
                lineTo(700f, 749f)
                lineTo(700f, 175f)
                lineTo(260f, 175f)
                lineTo(260f, 749f)
                lineTo(480f, 656f)
                close()
                moveTo(480f, 175f)
                lineTo(260f, 175f)
                lineTo(700f, 175f)
                lineTo(480f, 175f)
                close()
            }
        }.build()
        return _BookmarkHeart!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkHeart: ImageVector? = null
