package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Coffee: ImageVector
    get() {
        if (_Coffee != null) {
            return _Coffee!!
        }
        _Coffee = ImageVector.Builder(
            name = "Coffee",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(442f, 718f)
                quadTo(326f, 718f, 243f, 637.96f)
                quadTo(160f, 557.91f, 160f, 443f)
                lineTo(160f, 180f)
                quadTo(160f, 155.25f, 177.63f, 137.62f)
                quadTo(195.25f, 120f, 220f, 120f)
                lineTo(749f, 120f)
                quadTo(803.27f, 120f, 841.64f, 157f)
                quadTo(880f, 194f, 880f, 248f)
                quadTo(880f, 308f, 843f, 354f)
                quadTo(806f, 400f, 749f, 400f)
                lineTo(724f, 400f)
                lineTo(724f, 443f)
                quadTo(724f, 557.91f, 641f, 637.96f)
                quadTo(558f, 718f, 442f, 718f)
                close()
                moveTo(220f, 340f)
                lineTo(664f, 340f)
                lineTo(664f, 180f)
                lineTo(220f, 180f)
                lineTo(220f, 340f)
                close()
                moveTo(442f, 658f)
                quadTo(533f, 658f, 598.5f, 596f)
                quadTo(664f, 534f, 664f, 443f)
                lineTo(664f, 400f)
                lineTo(220f, 400f)
                lineTo(220f, 443f)
                quadTo(220f, 534f, 285.5f, 596f)
                quadTo(351f, 658f, 442f, 658f)
                close()
                moveTo(724f, 340f)
                lineTo(749f, 340f)
                quadTo(782f, 340f, 801f, 311.5f)
                quadTo(820f, 283f, 820f, 248f)
                quadTo(820f, 219f, 799f, 199.5f)
                quadTo(778f, 180f, 749f, 180f)
                lineTo(724f, 180f)
                lineTo(724f, 340f)
                close()
                moveTo(190f, 840f)
                quadTo(177.25f, 840f, 168.63f, 831.32f)
                quadTo(160f, 822.65f, 160f, 809.82f)
                quadTo(160f, 797f, 168.63f, 788.5f)
                quadTo(177.25f, 780f, 190f, 780f)
                lineTo(770f, 780f)
                quadTo(782.75f, 780f, 791.38f, 788.68f)
                quadTo(800f, 797.35f, 800f, 810.18f)
                quadTo(800f, 823f, 791.38f, 831.5f)
                quadTo(782.75f, 840f, 770f, 840f)
                lineTo(190f, 840f)
                close()
                moveTo(442f, 400f)
                close()
            }
        }.build()
        return _Coffee!!
    }

@Suppress("ObjectPropertyName")
private var _Coffee: ImageVector? = null
