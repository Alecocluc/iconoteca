package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Score: ImageVector
    get() {
        if (_Score != null) {
            return _Score!!
        }
        _Score = ImageVector.Builder(
            name = "Score",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(520f, 684f)
                lineTo(780f, 424f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 690f)
                lineTo(332f, 538f)
                quadTo(341f, 529f, 353f, 529f)
                quadTo(365f, 529f, 374f, 538f)
                lineTo(520f, 684f)
                close()
                moveTo(493f, 466.92f)
                quadTo(486f, 459.83f, 486f, 449f)
                lineTo(486f, 259f)
                quadTo(486f, 248.17f, 493.12f, 241.08f)
                quadTo(500.23f, 234f, 511.12f, 234f)
                quadTo(522f, 234f, 529f, 241.08f)
                quadTo(536f, 248.17f, 536f, 259f)
                lineTo(536f, 449f)
                quadTo(536f, 459.83f, 528.88f, 466.92f)
                quadTo(521.77f, 474f, 510.88f, 474f)
                quadTo(500f, 474f, 493f, 466.92f)
                close()
                moveTo(596f, 347f)
                lineTo(634f, 437f)
                quadTo(639f, 451f, 631.24f, 462.5f)
                quadTo(623.48f, 474f, 607f, 474f)
                quadTo(599.26f, 474f, 592.63f, 470f)
                quadTo(586f, 466f, 583f, 458f)
                lineTo(536f, 354f)
                lineTo(583f, 249f)
                quadTo(586f, 242f, 592.63f, 238f)
                quadTo(599.26f, 234f, 607f, 234f)
                quadTo(622f, 234f, 629.5f, 246f)
                quadTo(637f, 258f, 631f, 272f)
                lineTo(596f, 347f)
                close()
                moveTo(323f, 424f)
                lineTo(401f, 424f)
                quadTo(411.83f, 424f, 418.92f, 431.12f)
                quadTo(426f, 438.23f, 426f, 449.12f)
                quadTo(426f, 460f, 418.92f, 467f)
                quadTo(411.83f, 474f, 401f, 474f)
                lineTo(298f, 474f)
                quadTo(287.17f, 474f, 280.08f, 466.92f)
                quadTo(273f, 459.83f, 273f, 449f)
                lineTo(273f, 350f)
                quadTo(273f, 339.17f, 280.08f, 332.08f)
                quadTo(287.17f, 325f, 298f, 325f)
                lineTo(376f, 325f)
                lineTo(376f, 284f)
                lineTo(298f, 284f)
                quadTo(287.17f, 284f, 280.08f, 276.88f)
                quadTo(273f, 269.77f, 273f, 258.88f)
                quadTo(273f, 248f, 280.08f, 241f)
                quadTo(287.17f, 234f, 298f, 234f)
                lineTo(401f, 234f)
                quadTo(411.83f, 234f, 418.92f, 241.08f)
                quadTo(426f, 248.17f, 426f, 259f)
                lineTo(426f, 350f)
                quadTo(426f, 360.83f, 418.92f, 367.92f)
                quadTo(411.83f, 375f, 401f, 375f)
                lineTo(323f, 375f)
                lineTo(323f, 424f)
                close()
                moveTo(353f, 602f)
                lineTo(175f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 509f)
                lineTo(541f, 748f)
                quadTo(532f, 757f, 520f, 757f)
                quadTo(508f, 757f, 499f, 748f)
                lineTo(353f, 602f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _Score!!
    }

@Suppress("ObjectPropertyName")
private var _Score: ImageVector? = null
