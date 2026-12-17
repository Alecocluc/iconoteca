package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Login: ImageVector
    get() {
        if (_Login != null) {
            return _Login!!
        }
        _Login = ImageVector.Builder(
            name = "Login",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(511f, 840f)
                quadTo(498.25f, 840f, 489.63f, 831.32f)
                quadTo(481f, 822.65f, 481f, 809.82f)
                quadTo(481f, 797f, 489.63f, 788.5f)
                quadTo(498.25f, 780f, 511f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(511f, 180f)
                quadTo(498.25f, 180f, 489.63f, 171.32f)
                quadTo(481f, 162.65f, 481f, 149.82f)
                quadTo(481f, 137f, 489.63f, 128.5f)
                quadTo(498.25f, 120f, 511f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(511f, 840f)
                close()
                moveTo(485f, 510f)
                lineTo(150f, 510f)
                quadTo(137.25f, 510f, 128.63f, 501.32f)
                quadTo(120f, 492.65f, 120f, 479.82f)
                quadTo(120f, 467f, 128.63f, 458.5f)
                quadTo(137.25f, 450f, 150f, 450f)
                lineTo(483f, 450f)
                lineTo(402f, 369f)
                quadTo(393f, 360f, 393.5f, 348f)
                quadTo(394f, 336f, 403f, 327f)
                quadTo(412f, 318f, 424.5f, 318f)
                quadTo(437f, 318f, 446f, 327f)
                lineTo(579f, 460f)
                quadTo(588f, 469f, 588f, 481f)
                quadTo(588f, 493f, 579f, 502f)
                lineTo(447f, 634f)
                quadTo(438.2f, 643f, 426.1f, 642.5f)
                quadTo(414f, 642f, 404.61f, 633f)
                quadTo(396f, 624f, 396f, 611.5f)
                quadTo(396f, 599f, 405f, 590f)
                lineTo(485f, 510f)
                close()
            }
        }.build()
        return _Login!!
    }

@Suppress("ObjectPropertyName")
private var _Login: ImageVector? = null
