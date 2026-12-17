package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.GameStickRight: ImageVector
    get() {
        if (_GameStickRight != null) {
            return _GameStickRight!!
        }
        _GameStickRight = ImageVector.Builder(
            name = "GameStickRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(721f, 522.92f)
                quadTo(820f, 470.84f, 820f, 396.92f)
                quadTo(820f, 323f, 721f, 271f)
                quadTo(622f, 219f, 480f, 219f)
                quadTo(338f, 219f, 239f, 271.08f)
                quadTo(140f, 323.16f, 140f, 397.08f)
                quadTo(140f, 471f, 239f, 523f)
                quadTo(338f, 575f, 480f, 575f)
                quadTo(622f, 575f, 721f, 522.92f)
                close()
                moveTo(674f, 604f)
                lineTo(674f, 740f)
                quadTo(674f, 764.75f, 656.38f, 782.37f)
                quadTo(638.75f, 800f, 614f, 800f)
                lineTo(345f, 800f)
                quadTo(320.25f, 800f, 302.63f, 782.37f)
                quadTo(285f, 764.75f, 285f, 740f)
                lineTo(285f, 604f)
                quadTo(193f, 573f, 136.5f, 518.49f)
                quadTo(80f, 463.98f, 80f, 397.2f)
                quadTo(80f, 298f, 196.5f, 229f)
                quadTo(313f, 160f, 480f, 160f)
                quadTo(647f, 160f, 763.5f, 229.25f)
                quadTo(880f, 298.49f, 880f, 397f)
                quadTo(880f, 464.24f, 823.5f, 519.12f)
                quadTo(767f, 574f, 674f, 604f)
                close()
                moveTo(480f, 397f)
                close()
                moveTo(416f, 503f)
                lineTo(446f, 503f)
                lineTo(446f, 421f)
                lineTo(483f, 421f)
                lineTo(532f, 503f)
                lineTo(566f, 503f)
                lineTo(510f, 412.15f)
                quadTo(530f, 404f, 540f, 390.64f)
                quadTo(550f, 377.27f, 550f, 357f)
                quadTo(550f, 327f, 531f, 312f)
                quadTo(512f, 297f, 475f, 297f)
                lineTo(416f, 297f)
                lineTo(416f, 503f)
                close()
                moveTo(446f, 393f)
                lineTo(446f, 326f)
                lineTo(473f, 326f)
                quadTo(496f, 326f, 507.5f, 334f)
                quadTo(519f, 342f, 519f, 358.94f)
                quadTo(519f, 377f, 508f, 385f)
                quadTo(497f, 393f, 473f, 393f)
                lineTo(446f, 393f)
                close()
            }
        }.build()
        return _GameStickRight!!
    }

@Suppress("ObjectPropertyName")
private var _GameStickRight: ImageVector? = null
