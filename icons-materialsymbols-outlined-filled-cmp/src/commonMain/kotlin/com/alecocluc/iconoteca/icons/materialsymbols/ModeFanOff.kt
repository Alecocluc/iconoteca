package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ModeFanOff: ImageVector
    get() {
        if (_ModeFanOff != null) {
            return _ModeFanOff!!
        }
        _ModeFanOff = ImageVector.Builder(
            name = "ModeFanOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(880f, 536f)
                quadTo(880f, 587f, 848f, 613.5f)
                quadTo(816f, 640f, 777f, 640f)
                quadTo(756f, 640f, 734f, 632.5f)
                quadTo(712f, 625f, 695f, 608f)
                lineTo(321f, 234f)
                quadTo(324f, 171f, 378.5f, 125.5f)
                quadTo(433f, 80f, 536f, 80f)
                quadTo(587f, 80f, 613.5f, 110.5f)
                quadTo(640f, 141f, 640f, 179f)
                quadTo(640f, 205f, 628.5f, 230f)
                quadTo(617f, 255f, 593f, 271f)
                quadTo(567f, 288f, 552.5f, 316f)
                quadTo(538f, 344f, 536f, 374f)
                lineTo(538.5f, 374f)
                quadTo(539f, 374f, 539f, 376f)
                lineTo(654f, 333f)
                quadTo(671f, 327f, 686.5f, 323.5f)
                quadTo(702f, 320f, 719f, 320f)
                quadTo(800f, 320f, 840f, 387f)
                quadTo(880f, 454f, 880f, 536f)
                close()
                moveTo(833f, 919f)
                lineTo(640f, 725f)
                quadTo(636f, 787f, 581.5f, 833.5f)
                quadTo(527f, 880f, 424f, 880f)
                quadTo(373f, 880f, 346.5f, 849.5f)
                quadTo(320f, 819f, 320f, 780f)
                quadTo(320f, 754f, 331.5f, 729.5f)
                quadTo(343f, 705f, 367f, 689f)
                quadTo(389f, 675f, 403.5f, 651.5f)
                quadTo(418f, 628f, 425f, 587f)
                quadTo(424f, 585f, 423.5f, 585f)
                lineTo(422f, 585f)
                lineTo(306f, 626f)
                quadTo(289f, 632f, 273f, 636f)
                quadTo(257f, 640f, 240f, 640f)
                quadTo(177f, 640f, 128.5f, 585f)
                quadTo(80f, 530f, 80f, 424f)
                quadTo(80f, 373f, 110.5f, 346.5f)
                quadTo(141f, 320f, 179f, 320f)
                quadTo(202f, 320f, 224.5f, 325.5f)
                quadTo(247f, 331f, 263f, 348f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                close()
            }
        }.build()
        return _ModeFanOff!!
    }

@Suppress("ObjectPropertyName")
private var _ModeFanOff: ImageVector? = null
