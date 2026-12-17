package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.GameStickR3: ImageVector
    get() {
        if (_GameStickR3 != null) {
            return _GameStickR3!!
        }
        _GameStickR3 = ImageVector.Builder(
            name = "GameStickR3",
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
                quadTo(820f, 551f, 820f, 477f)
                quadTo(820f, 403f, 721f, 351f)
                quadTo(622f, 299f, 480f, 299f)
                quadTo(338f, 299f, 239f, 351f)
                quadTo(140f, 403f, 140f, 477f)
                quadTo(140f, 551f, 239f, 603f)
                quadTo(338f, 655f, 480f, 655f)
                quadTo(622f, 655f, 721f, 603f)
                close()
                moveTo(674f, 684f)
                lineTo(674f, 820f)
                quadTo(674f, 845f, 656.5f, 862.5f)
                quadTo(639f, 880f, 614f, 880f)
                lineTo(345f, 880f)
                quadTo(320f, 880f, 302.5f, 862.5f)
                quadTo(285f, 845f, 285f, 820f)
                lineTo(285f, 684f)
                quadTo(193f, 653f, 136.5f, 598.5f)
                quadTo(80f, 544f, 80f, 477f)
                quadTo(80f, 378f, 196.5f, 309f)
                quadTo(313f, 240f, 480f, 240f)
                quadTo(647f, 240f, 763.5f, 309f)
                quadTo(880f, 378f, 880f, 477f)
                quadTo(880f, 544f, 823.5f, 599f)
                quadTo(767f, 654f, 674f, 684f)
                close()
                moveTo(480f, 477f)
                close()
                moveTo(416f, 583f)
                lineTo(446f, 583f)
                lineTo(446f, 501f)
                lineTo(483f, 501f)
                lineTo(532f, 583f)
                lineTo(566f, 583f)
                lineTo(510f, 492f)
                quadTo(530f, 484f, 540f, 470.5f)
                quadTo(550f, 457f, 550f, 437f)
                quadTo(550f, 407f, 531f, 392f)
                quadTo(512f, 377f, 475f, 377f)
                lineTo(416f, 377f)
                lineTo(416f, 583f)
                close()
                moveTo(446f, 473f)
                lineTo(446f, 406f)
                lineTo(473f, 406f)
                quadTo(496f, 406f, 507.5f, 414f)
                quadTo(519f, 422f, 519f, 439f)
                quadTo(519f, 457f, 508f, 465f)
                quadTo(497f, 473f, 473f, 473f)
                lineTo(446f, 473f)
                close()
            }
        }.build()
        return _GameStickR3!!
    }

@Suppress("ObjectPropertyName")
private var _GameStickR3: ImageVector? = null
