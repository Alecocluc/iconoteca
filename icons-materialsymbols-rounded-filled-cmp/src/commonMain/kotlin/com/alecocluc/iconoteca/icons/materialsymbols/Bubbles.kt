package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Bubbles: ImageVector
    get() {
        if (_Bubbles != null) {
            return _Bubbles!!
        }
        _Bubbles = ImageVector.Builder(
            name = "Bubbles",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(501f, 520f)
                lineTo(377f, 396f)
                quadTo(368f, 387f, 368f, 375f)
                quadTo(368f, 363f, 377f, 354f)
                quadTo(386f, 345f, 398.5f, 345f)
                quadTo(411f, 345f, 420f, 354f)
                lineTo(543f, 477f)
                lineTo(543f, 404f)
                quadTo(543f, 391.25f, 551.68f, 382.62f)
                quadTo(560.35f, 374f, 573.18f, 374f)
                quadTo(586f, 374f, 594.5f, 382.62f)
                quadTo(603f, 391.25f, 603f, 404f)
                lineTo(603f, 550f)
                quadTo(603f, 562.75f, 594.38f, 571.37f)
                quadTo(585.75f, 580f, 573f, 580f)
                lineTo(427f, 580f)
                quadTo(414.25f, 580f, 405.63f, 571.32f)
                quadTo(397f, 562.65f, 397f, 549.82f)
                quadTo(397f, 537f, 405.63f, 528.5f)
                quadTo(414.25f, 520f, 427f, 520f)
                lineTo(501f, 520f)
                close()
                moveTo(770f, 800f)
                quadTo(725f, 800f, 692.5f, 767.5f)
                quadTo(660f, 735f, 660f, 689.5f)
                quadTo(660f, 644f, 692.5f, 612f)
                quadTo(725f, 580f, 770.5f, 580f)
                quadTo(816f, 580f, 848f, 612.08f)
                quadTo(880f, 644.17f, 880f, 690f)
                quadTo(880f, 735f, 847.92f, 767.5f)
                quadTo(815.83f, 800f, 770f, 800f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 490f)
                quadTo(880f, 502.75f, 871.32f, 511.37f)
                quadTo(862.65f, 520f, 849.82f, 520f)
                quadTo(837f, 520f, 828.5f, 511.37f)
                quadTo(820f, 502.75f, 820f, 490f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(570f, 740f)
                quadTo(582.75f, 740f, 591.38f, 748.68f)
                quadTo(600f, 757.35f, 600f, 770.18f)
                quadTo(600f, 783f, 591.38f, 791.5f)
                quadTo(582.75f, 800f, 570f, 800f)
                lineTo(140f, 800f)
                close()
            }
        }.build()
        return _Bubbles!!
    }

@Suppress("ObjectPropertyName")
private var _Bubbles: ImageVector? = null
