package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PinInvoke: ImageVector
    get() {
        if (_PinInvoke != null) {
            return _PinInvoke!!
        }
        _PinInvoke = ImageVector.Builder(
            name = "PinInvoke",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(570f, 160f)
                quadTo(582.75f, 160f, 591.38f, 168.68f)
                quadTo(600f, 177.35f, 600f, 190.18f)
                quadTo(600f, 203f, 591.38f, 211.5f)
                quadTo(582.75f, 220f, 570f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 470f)
                quadTo(820f, 457.25f, 828.68f, 448.62f)
                quadTo(837.35f, 440f, 850.18f, 440f)
                quadTo(863f, 440f, 871.5f, 448.62f)
                quadTo(880f, 457.25f, 880f, 470f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(540f, 503f)
                lineTo(416f, 627f)
                quadTo(407f, 636f, 395f, 635.5f)
                quadTo(383f, 635f, 373.61f, 626f)
                quadTo(365f, 617f, 365f, 605f)
                quadTo(365f, 593f, 374f, 584f)
                lineTo(498f, 460f)
                lineTo(424f, 460f)
                quadTo(411.25f, 460f, 402.63f, 451.32f)
                quadTo(394f, 442.65f, 394f, 429.82f)
                quadTo(394f, 417f, 402.63f, 408.5f)
                quadTo(411.25f, 400f, 424f, 400f)
                lineTo(570f, 400f)
                quadTo(582.75f, 400f, 591.38f, 408.62f)
                quadTo(600f, 417.25f, 600f, 430f)
                lineTo(600f, 576f)
                quadTo(600f, 588.75f, 591.32f, 597.37f)
                quadTo(582.65f, 606f, 569.82f, 606f)
                quadTo(557f, 606f, 548.5f, 597.37f)
                quadTo(540f, 588.75f, 540f, 576f)
                lineTo(540f, 503f)
                close()
                moveTo(770f, 380f)
                quadTo(725f, 380f, 692.5f, 347.92f)
                quadTo(660f, 315.83f, 660f, 270f)
                quadTo(660f, 225f, 692.5f, 192.5f)
                quadTo(725f, 160f, 770.5f, 160f)
                quadTo(816f, 160f, 848f, 192.5f)
                quadTo(880f, 225f, 880f, 270.5f)
                quadTo(880f, 316f, 847.92f, 348f)
                quadTo(815.83f, 380f, 770f, 380f)
                close()
            }
        }.build()
        return _PinInvoke!!
    }

@Suppress("ObjectPropertyName")
private var _PinInvoke: ImageVector? = null
