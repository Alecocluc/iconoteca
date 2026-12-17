package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Unpublished: ImageVector
    get() {
        if (_Unpublished != null) {
            return _Unpublished!!
        }
        _Unpublished = ImageVector.Builder(
            name = "Unpublished",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(395f, 880f, 322f, 849.5f)
                quadTo(249f, 819f, 195f, 765f)
                quadTo(141f, 711f, 110.5f, 638f)
                quadTo(80f, 565f, 80f, 480f)
                quadTo(80f, 412f, 100f, 352f)
                quadTo(120f, 292f, 156f, 242f)
                lineTo(47f, 133f)
                quadTo(38f, 124f, 38f, 111.5f)
                quadTo(38f, 99f, 47f, 90f)
                quadTo(56f, 81f, 68.5f, 81f)
                quadTo(81f, 81f, 90f, 90f)
                lineTo(855f, 855f)
                quadTo(864f, 864f, 864f, 876f)
                quadTo(864f, 888f, 855f, 897f)
                quadTo(846f, 906f, 833.5f, 906f)
                quadTo(821f, 906f, 812f, 897f)
                lineTo(718f, 804f)
                quadTo(668f, 840f, 608f, 860f)
                quadTo(548f, 880f, 480f, 880f)
                close()
                moveTo(681f, 356f)
                quadTo(671f, 347f, 657.5f, 347.5f)
                quadTo(644f, 348f, 635f, 357f)
                lineTo(539f, 453f)
                lineTo(277f, 191f)
                quadTo(263f, 177f, 265f, 158f)
                quadTo(267f, 139f, 284f, 129f)
                quadTo(328f, 105f, 377f, 92.5f)
                quadTo(426f, 80f, 480f, 80f)
                quadTo(564f, 80f, 637f, 111f)
                quadTo(710f, 142f, 764f, 196f)
                quadTo(818f, 250f, 849f, 323f)
                quadTo(880f, 396f, 880f, 480f)
                quadTo(880f, 534f, 867.5f, 583f)
                quadTo(855f, 632f, 831f, 676f)
                quadTo(822f, 693f, 802.5f, 695f)
                quadTo(783f, 697f, 769f, 683f)
                lineTo(585f, 498f)
                lineTo(681f, 402f)
                quadTo(691f, 392f, 691f, 379f)
                quadTo(691f, 366f, 681f, 356f)
                close()
                moveTo(278f, 518f)
                lineTo(400f, 641f)
                quadTo(409f, 650f, 421f, 650f)
                quadTo(433f, 650f, 442f, 641f)
                lineTo(499f, 584f)
                lineTo(453f, 539f)
                lineTo(421f, 571f)
                lineTo(323f, 473f)
                quadTo(314f, 464f, 301f, 464f)
                quadTo(288f, 464f, 278f, 474f)
                quadTo(269f, 483f, 269f, 496f)
                quadTo(269f, 509f, 278f, 518f)
                close()
            }
        }.build()
        return _Unpublished!!
    }

@Suppress("ObjectPropertyName")
private var _Unpublished: ImageVector? = null
