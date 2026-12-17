package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BookmarkFlag: ImageVector
    get() {
        if (_BookmarkFlag != null) {
            return _BookmarkFlag!!
        }
        _BookmarkFlag = ImageVector.Builder(
            name = "BookmarkFlag",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(435f, 530f)
                lineTo(435f, 435f)
                lineTo(580f, 435f)
                quadTo(588.5f, 435f, 592.75f, 427f)
                quadTo(597f, 419f, 592f, 411f)
                lineTo(554f, 360f)
                lineTo(592f, 309f)
                quadTo(597f, 301f, 592.75f, 293f)
                quadTo(588.5f, 285f, 580f, 285f)
                lineTo(415f, 285f)
                quadTo(402.25f, 285f, 393.63f, 293.62f)
                quadTo(385f, 302.25f, 385f, 315f)
                lineTo(385f, 530f)
                quadTo(385f, 540.83f, 392.12f, 547.92f)
                quadTo(399.23f, 555f, 410.12f, 555f)
                quadTo(421f, 555f, 428f, 547.92f)
                quadTo(435f, 540.83f, 435f, 530f)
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
        return _BookmarkFlag!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkFlag: ImageVector? = null
