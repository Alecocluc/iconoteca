package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BookmarkStar: ImageVector
    get() {
        if (_BookmarkStar != null) {
            return _BookmarkStar!!
        }
        _BookmarkStar = ImageVector.Builder(
            name = "BookmarkStar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 505f)
                lineTo(541f, 542f)
                quadTo(549f, 547f, 557f, 541f)
                quadTo(565f, 535f, 563f, 525f)
                lineTo(547f, 456f)
                lineTo(600f, 410f)
                quadTo(608f, 403f, 605f, 394f)
                quadTo(602f, 385f, 592f, 384f)
                lineTo(522f, 378f)
                lineTo(494f, 312f)
                quadTo(490.13f, 303f, 480.06f, 303f)
                quadTo(470f, 303f, 466f, 312f)
                lineTo(438f, 378f)
                lineTo(368f, 384f)
                quadTo(358f, 385f, 355f, 394f)
                quadTo(352f, 403f, 360f, 410f)
                lineTo(413f, 456f)
                lineTo(397f, 525f)
                quadTo(395f, 535f, 403f, 541f)
                quadTo(411f, 547f, 419f, 542f)
                lineTo(480f, 505f)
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
        return _BookmarkStar!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkStar: ImageVector? = null
