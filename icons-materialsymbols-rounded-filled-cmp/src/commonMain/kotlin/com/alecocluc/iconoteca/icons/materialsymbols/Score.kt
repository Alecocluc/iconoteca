package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Score: ImageVector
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
                moveTo(780f, 509f)
                lineTo(780f, 424f)
                lineTo(520f, 684f)
                lineTo(374f, 538f)
                quadTo(365f, 529f, 353f, 529f)
                quadTo(341f, 529f, 332f, 538f)
                lineTo(180f, 690f)
                lineTo(180f, 775f)
                lineTo(353f, 602f)
                lineTo(499f, 748f)
                quadTo(508f, 757f, 520f, 757f)
                quadTo(532f, 757f, 541f, 748f)
                lineTo(780f, 509f)
                close()
                moveTo(529f, 467f)
                quadTo(536f, 460f, 536f, 449f)
                lineTo(536f, 259f)
                quadTo(536f, 248f, 529f, 241f)
                quadTo(522f, 234f, 511f, 234f)
                quadTo(500f, 234f, 493f, 241f)
                quadTo(486f, 248f, 486f, 259f)
                lineTo(486f, 449f)
                quadTo(486f, 460f, 493f, 467f)
                quadTo(500f, 474f, 511f, 474f)
                quadTo(522f, 474f, 529f, 467f)
                close()
                moveTo(596f, 347f)
                lineTo(631f, 272f)
                quadTo(637f, 258f, 629.5f, 246f)
                quadTo(622f, 234f, 607f, 234f)
                quadTo(599f, 234f, 592.5f, 238f)
                quadTo(586f, 242f, 583f, 249f)
                lineTo(536f, 354f)
                lineTo(583f, 458f)
                quadTo(586f, 466f, 592.5f, 470f)
                quadTo(599f, 474f, 607f, 474f)
                quadTo(623f, 474f, 631f, 462.5f)
                quadTo(639f, 451f, 634f, 437f)
                lineTo(596f, 347f)
                close()
                moveTo(323f, 424f)
                lineTo(323f, 375f)
                lineTo(401f, 375f)
                quadTo(412f, 375f, 419f, 368f)
                quadTo(426f, 361f, 426f, 350f)
                lineTo(426f, 259f)
                quadTo(426f, 248f, 419f, 241f)
                quadTo(412f, 234f, 401f, 234f)
                lineTo(298f, 234f)
                quadTo(287f, 234f, 280f, 241f)
                quadTo(273f, 248f, 273f, 259f)
                quadTo(273f, 270f, 280f, 277f)
                quadTo(287f, 284f, 298f, 284f)
                lineTo(376f, 284f)
                lineTo(376f, 325f)
                lineTo(298f, 325f)
                quadTo(287f, 325f, 280f, 332f)
                quadTo(273f, 339f, 273f, 350f)
                lineTo(273f, 449f)
                quadTo(273f, 460f, 280f, 467f)
                quadTo(287f, 474f, 298f, 474f)
                lineTo(401f, 474f)
                quadTo(412f, 474f, 419f, 467f)
                quadTo(426f, 460f, 426f, 449f)
                quadTo(426f, 438f, 419f, 431f)
                quadTo(412f, 424f, 401f, 424f)
                lineTo(323f, 424f)
                close()
            }
        }.build()
        return _Score!!
    }

@Suppress("ObjectPropertyName")
private var _Score: ImageVector? = null
