package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.GameStickRight: ImageVector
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
                moveTo(674f, 604f)
                lineTo(674f, 740f)
                quadTo(674f, 765f, 656.5f, 782.5f)
                quadTo(639f, 800f, 614f, 800f)
                lineTo(345f, 800f)
                quadTo(320f, 800f, 302.5f, 782.5f)
                quadTo(285f, 765f, 285f, 740f)
                lineTo(285f, 604f)
                quadTo(193f, 573f, 136.5f, 518.5f)
                quadTo(80f, 464f, 80f, 397f)
                quadTo(80f, 298f, 196.5f, 229f)
                quadTo(313f, 160f, 480f, 160f)
                quadTo(647f, 160f, 763.5f, 229f)
                quadTo(880f, 298f, 880f, 397f)
                quadTo(880f, 464f, 823.5f, 519f)
                quadTo(767f, 574f, 674f, 604f)
                close()
                moveTo(416f, 503f)
                lineTo(446f, 503f)
                lineTo(446f, 421f)
                lineTo(483f, 421f)
                lineTo(532f, 503f)
                lineTo(566f, 503f)
                lineTo(510f, 412f)
                quadTo(530f, 404f, 540f, 390.5f)
                quadTo(550f, 377f, 550f, 357f)
                quadTo(550f, 327f, 531f, 312f)
                quadTo(512f, 297f, 475f, 297f)
                lineTo(416f, 297f)
                lineTo(416f, 503f)
                close()
                moveTo(446f, 393f)
                lineTo(446f, 326f)
                lineTo(473f, 326f)
                quadTo(496f, 326f, 507.5f, 334f)
                quadTo(519f, 342f, 519f, 359f)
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
