package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CookieOff: ImageVector
    get() {
        if (_CookieOff != null) {
            return _CookieOff!!
        }
        _CookieOff = ImageVector.Builder(
            name = "CookieOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(340f, 602f)
                quadTo(366f, 602f, 384f, 584f)
                quadTo(402f, 566f, 402f, 540f)
                quadTo(402f, 514f, 384f, 496f)
                quadTo(366f, 478f, 340f, 478f)
                quadTo(314f, 478f, 296f, 496f)
                quadTo(278f, 514f, 278f, 540f)
                quadTo(278f, 566f, 296f, 584f)
                quadTo(314f, 602f, 340f, 602f)
                close()
                moveTo(833f, 919f)
                lineTo(718f, 804f)
                quadTo(668f, 840f, 608f, 860f)
                quadTo(548f, 880f, 480f, 880f)
                quadTo(395f, 880f, 322f, 849.5f)
                quadTo(249f, 819f, 195f, 765f)
                quadTo(141f, 711f, 110.5f, 638f)
                quadTo(80f, 565f, 80f, 480f)
                quadTo(80f, 412f, 100f, 352f)
                quadTo(120f, 292f, 156f, 242f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                close()
                moveTo(803f, 717f)
                lineTo(243f, 157f)
                quadTo(307f, 109f, 386.5f, 89f)
                quadTo(466f, 69f, 552f, 86f)
                quadTo(546f, 131f, 560f, 171f)
                quadTo(574f, 211f, 602.5f, 239f)
                quadTo(631f, 267f, 671f, 280f)
                quadTo(711f, 293f, 755f, 286f)
                quadTo(735f, 347f, 777f, 395.5f)
                quadTo(819f, 444f, 879f, 449f)
                quadTo(886f, 524f, 865.5f, 592f)
                quadTo(845f, 660f, 803f, 717f)
                close()
            }
        }.build()
        return _CookieOff!!
    }

@Suppress("ObjectPropertyName")
private var _CookieOff: ImageVector? = null
