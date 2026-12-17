package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MenstrualHealth: ImageVector
    get() {
        if (_MenstrualHealth != null) {
            return _MenstrualHealth!!
        }
        _MenstrualHealth = ImageVector.Builder(
            name = "MenstrualHealth",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(165f, 717.5f)
                quadTo(159f, 717f, 154f, 712f)
                quadTo(118f, 661f, 99f, 602f)
                quadTo(80f, 543f, 80f, 480f)
                lineTo(80f, 160f)
                quadTo(80f, 141f, 96.5f, 133f)
                quadTo(113f, 125f, 128f, 136f)
                lineTo(284f, 253f)
                quadTo(292f, 259f, 293f, 269f)
                quadTo(294f, 279f, 289f, 287f)
                quadTo(244f, 360f, 207f, 437f)
                quadTo(170f, 514f, 170f, 600f)
                quadTo(170f, 623f, 173f, 646f)
                quadTo(176f, 669f, 183f, 691f)
                quadTo(185f, 699f, 183f, 705.5f)
                quadTo(181f, 712f, 176f, 715f)
                quadTo(171f, 718f, 165f, 717.5f)
                close()
                moveTo(303f, 777f)
                quadTo(230f, 704f, 230f, 600f)
                quadTo(230f, 512f, 287.5f, 402f)
                quadTo(345f, 292f, 443f, 168f)
                quadTo(457f, 150f, 480f, 149.5f)
                quadTo(503f, 149f, 517f, 167f)
                quadTo(614f, 290f, 672f, 401f)
                quadTo(730f, 512f, 730f, 600f)
                quadTo(730f, 704f, 657f, 777f)
                quadTo(584f, 850f, 480f, 850f)
                quadTo(376f, 850f, 303f, 777f)
                close()
                moveTo(775.5f, 705.5f)
                quadTo(773f, 699f, 777f, 691f)
                quadTo(784f, 669f, 787f, 646f)
                quadTo(790f, 623f, 790f, 600f)
                quadTo(790f, 514f, 753f, 437f)
                quadTo(716f, 360f, 671f, 287f)
                quadTo(666f, 279f, 667f, 269f)
                quadTo(668f, 259f, 676f, 253f)
                lineTo(832f, 136f)
                quadTo(847f, 125f, 863.5f, 133f)
                quadTo(880f, 141f, 880f, 160f)
                lineTo(880f, 480f)
                quadTo(880f, 543f, 861f, 602f)
                quadTo(842f, 661f, 806f, 712f)
                quadTo(801f, 718f, 794.5f, 719f)
                quadTo(788f, 720f, 783f, 716f)
                quadTo(778f, 712f, 775.5f, 705.5f)
                close()
            }
        }.build()
        return _MenstrualHealth!!
    }

@Suppress("ObjectPropertyName")
private var _MenstrualHealth: ImageVector? = null
