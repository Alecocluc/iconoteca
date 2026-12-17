package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.VisibilityOff: ImageVector
    get() {
        if (_VisibilityOff != null) {
            return _VisibilityOff!!
        }
        _VisibilityOff = ImageVector.Builder(
            name = "VisibilityOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(816f, 896f)
                lineTo(648f, 731f)
                quadTo(613f, 745f, 569f, 752.5f)
                quadTo(525f, 760f, 480f, 760f)
                quadTo(334f, 760f, 215f, 678.5f)
                quadTo(96f, 597f, 40f, 460f)
                quadTo(60f, 408f, 95.5f, 358.5f)
                quadTo(131f, 309f, 182f, 264f)
                lineTo(56f, 138f)
                lineTo(98f, 95f)
                lineTo(855f, 852f)
                lineTo(816f, 896f)
                close()
                moveTo(480f, 630f)
                quadTo(494f, 630f, 510f, 627.5f)
                quadTo(526f, 625f, 537f, 620f)
                lineTo(320f, 403f)
                quadTo(315f, 415f, 312.5f, 430f)
                quadTo(310f, 445f, 310f, 460f)
                quadTo(310f, 532f, 360f, 581f)
                quadTo(410f, 630f, 480f, 630f)
                close()
                moveTo(758f, 670f)
                lineTo(629f, 541f)
                quadTo(639f, 525f, 644.5f, 503.5f)
                quadTo(650f, 482f, 650f, 460f)
                quadTo(650f, 389f, 600.5f, 339.5f)
                quadTo(551f, 290f, 480f, 290f)
                quadTo(458f, 290f, 437f, 295f)
                quadTo(416f, 300f, 399f, 311f)
                lineTo(289f, 200f)
                quadTo(324f, 184f, 378.5f, 172f)
                quadTo(433f, 160f, 485f, 160f)
                quadTo(628f, 160f, 746.5f, 241.5f)
                quadTo(865f, 323f, 920f, 460f)
                quadTo(894f, 524f, 853f, 577f)
                quadTo(812f, 630f, 758f, 670f)
                close()
                moveTo(585f, 497f)
                lineTo(443f, 355f)
                quadTo(472f, 344f, 503f, 350.5f)
                quadTo(534f, 357f, 557f, 379f)
                quadTo(580f, 402f, 589f, 430.5f)
                quadTo(598f, 459f, 585f, 497f)
                close()
            }
        }.build()
        return _VisibilityOff!!
    }

@Suppress("ObjectPropertyName")
private var _VisibilityOff: ImageVector? = null
