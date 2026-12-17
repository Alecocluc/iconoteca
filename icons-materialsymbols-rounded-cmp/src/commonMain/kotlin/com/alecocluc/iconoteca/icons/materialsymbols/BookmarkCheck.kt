package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BookmarkCheck: ImageVector
    get() {
        if (_BookmarkCheck != null) {
            return _BookmarkCheck!!
        }
        _BookmarkCheck = ImageVector.Builder(
            name = "BookmarkCheck",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(438f, 451f)
                lineTo(402f, 415f)
                quadTo(393f, 406f, 381f, 406.5f)
                quadTo(369f, 407f, 360f, 416f)
                quadTo(351f, 425f, 351f, 437f)
                quadTo(351f, 449f, 360f, 458f)
                lineTo(416f, 515f)
                quadTo(425.07f, 524f, 437.53f, 524f)
                quadTo(450f, 524f, 459f, 515f)
                lineTo(600f, 373f)
                quadTo(609f, 364f, 609f, 352f)
                quadTo(609f, 340f, 600f, 331f)
                quadTo(591f, 322f, 579f, 322f)
                quadTo(567f, 322f, 558f, 331f)
                lineTo(438f, 451f)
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
        return _BookmarkCheck!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkCheck: ImageVector? = null
