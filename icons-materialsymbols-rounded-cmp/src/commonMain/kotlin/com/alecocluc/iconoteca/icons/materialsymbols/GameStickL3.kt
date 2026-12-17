package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.GameStickL3: ImageVector
    get() {
        if (_GameStickL3 != null) {
            return _GameStickL3!!
        }
        _GameStickL3 = ImageVector.Builder(
            name = "GameStickL3",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 174f)
                lineTo(380f, 41f)
                lineTo(580f, 41f)
                lineTo(480f, 174f)
                close()
                moveTo(721f, 603f)
                quadTo(820f, 551f, 820f, 477.08f)
                quadTo(820f, 403.16f, 721f, 351.08f)
                quadTo(622f, 299f, 480f, 299f)
                quadTo(338f, 299f, 239f, 351.08f)
                quadTo(140f, 403.16f, 140f, 477.08f)
                quadTo(140f, 551f, 239f, 603f)
                quadTo(338f, 655f, 480f, 655f)
                quadTo(622f, 655f, 721f, 603f)
                close()
                moveTo(674f, 684f)
                lineTo(674f, 820f)
                quadTo(674f, 844.75f, 656.38f, 862.37f)
                quadTo(638.75f, 880f, 614f, 880f)
                lineTo(345f, 880f)
                quadTo(320.25f, 880f, 302.63f, 862.37f)
                quadTo(285f, 844.75f, 285f, 820f)
                lineTo(285f, 684f)
                quadTo(193f, 653f, 136.5f, 598.49f)
                quadTo(80f, 543.98f, 80f, 477.2f)
                quadTo(80f, 378f, 196.5f, 309f)
                quadTo(313f, 240f, 480f, 240f)
                quadTo(647f, 240f, 763.5f, 309.25f)
                quadTo(880f, 378.49f, 880f, 477f)
                quadTo(880f, 544.24f, 823.5f, 599.12f)
                quadTo(767f, 654f, 674f, 684f)
                close()
                moveTo(480f, 477f)
                close()
                moveTo(447f, 580f)
                lineTo(534f, 580f)
                quadTo(540.22f, 580f, 544.11f, 575.5f)
                quadTo(548f, 571f, 548f, 565f)
                quadTo(548f, 559f, 543.5f, 554.5f)
                quadTo(539f, 550f, 533f, 550f)
                lineTo(462f, 550f)
                lineTo(462f, 390f)
                quadTo(462f, 384f, 457.5f, 379.5f)
                quadTo(453f, 375f, 447f, 375f)
                quadTo(441f, 375f, 436.5f, 379.5f)
                quadTo(432f, 384f, 432f, 390f)
                lineTo(432f, 565f)
                quadTo(432f, 571f, 436.5f, 575.5f)
                quadTo(441f, 580f, 447f, 580f)
                close()
            }
        }.build()
        return _GameStickL3!!
    }

@Suppress("ObjectPropertyName")
private var _GameStickL3: ImageVector? = null
