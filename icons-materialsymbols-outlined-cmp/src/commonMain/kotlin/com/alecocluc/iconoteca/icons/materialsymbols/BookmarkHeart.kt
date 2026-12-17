package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BookmarkHeart: ImageVector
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
                moveTo(480f, 572f)
                quadTo(531f, 525f, 562.5f, 494.5f)
                quadTo(594f, 464f, 611f, 442f)
                quadTo(628f, 420f, 634f, 403.5f)
                quadTo(640f, 387f, 640f, 368f)
                quadTo(640f, 332f, 614f, 306f)
                quadTo(588f, 280f, 552f, 280f)
                quadTo(531f, 280f, 511.5f, 288.5f)
                quadTo(492f, 297f, 480f, 312f)
                quadTo(468f, 297f, 449f, 288.5f)
                quadTo(430f, 280f, 408f, 280f)
                quadTo(372f, 280f, 346f, 306f)
                quadTo(320f, 332f, 320f, 368f)
                quadTo(320f, 387f, 325.5f, 403f)
                quadTo(331f, 419f, 348f, 441f)
                quadTo(365f, 463f, 396f, 493.5f)
                quadTo(427f, 524f, 480f, 572f)
                close()
                moveTo(200f, 840f)
                lineTo(200f, 175f)
                quadTo(200f, 151f, 218f, 133f)
                quadTo(236f, 115f, 260f, 115f)
                lineTo(700f, 115f)
                quadTo(724f, 115f, 742f, 133f)
                quadTo(760f, 151f, 760f, 175f)
                lineTo(760f, 840f)
                lineTo(480f, 720f)
                lineTo(200f, 840f)
                close()
                moveTo(260f, 749f)
                lineTo(480f, 656f)
                lineTo(700f, 749f)
                lineTo(700f, 175f)
                lineTo(260f, 175f)
                lineTo(260f, 749f)
                close()
                moveTo(260f, 175f)
                lineTo(700f, 175f)
                lineTo(260f, 175f)
                close()
            }
        }.build()
        return _BookmarkHeart!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkHeart: ImageVector? = null
