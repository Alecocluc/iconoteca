package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Chess: ImageVector
    get() {
        if (_Chess != null) {
            return _Chess!!
        }
        _Chess = ImageVector.Builder(
            name = "Chess",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150f, 880f)
                quadTo(137f, 880f, 128.5f, 871.5f)
                quadTo(120f, 863f, 120f, 850f)
                lineTo(120f, 700f)
                quadTo(120f, 675f, 137.5f, 657.5f)
                quadTo(155f, 640f, 180f, 640f)
                lineTo(252f, 640f)
                lineTo(276f, 470f)
                lineTo(200f, 470f)
                quadTo(187f, 470f, 178.5f, 461.5f)
                quadTo(170f, 453f, 170f, 440f)
                quadTo(170f, 427f, 178.5f, 418.5f)
                quadTo(187f, 410f, 200f, 410f)
                lineTo(760f, 410f)
                quadTo(773f, 410f, 781.5f, 418.5f)
                quadTo(790f, 427f, 790f, 440f)
                quadTo(790f, 453f, 781.5f, 461.5f)
                quadTo(773f, 470f, 760f, 470f)
                lineTo(684f, 470f)
                lineTo(708f, 640f)
                lineTo(780f, 640f)
                quadTo(805f, 640f, 822.5f, 657.5f)
                quadTo(840f, 675f, 840f, 700f)
                lineTo(840f, 850f)
                quadTo(840f, 863f, 831.5f, 871.5f)
                quadTo(823f, 880f, 810f, 880f)
                lineTo(150f, 880f)
                close()
                moveTo(284f, 350f)
                quadTo(273f, 350f, 265f, 344f)
                quadTo(257f, 338f, 255f, 327f)
                lineTo(213f, 138f)
                quadTo(211f, 131f, 214f, 125.5f)
                quadTo(217f, 120f, 222f, 116f)
                quadTo(227f, 112f, 233.5f, 111.5f)
                quadTo(240f, 111f, 247f, 116f)
                quadTo(270f, 129f, 294.5f, 136f)
                quadTo(319f, 143f, 343f, 143f)
                quadTo(374f, 143f, 403f, 132f)
                quadTo(432f, 121f, 459f, 99f)
                quadTo(464f, 95f, 469.5f, 93f)
                quadTo(475f, 91f, 480f, 91f)
                quadTo(485f, 91f, 490.5f, 93f)
                quadTo(496f, 95f, 501f, 99f)
                quadTo(528f, 121f, 557f, 132f)
                quadTo(586f, 143f, 617f, 143f)
                quadTo(641f, 143f, 665.5f, 136.5f)
                quadTo(690f, 130f, 713f, 116f)
                quadTo(720f, 112f, 726.5f, 112f)
                quadTo(733f, 112f, 738f, 116f)
                quadTo(743f, 120f, 746f, 125.5f)
                quadTo(749f, 131f, 747f, 138f)
                lineTo(705f, 327f)
                quadTo(703f, 338f, 695f, 344f)
                quadTo(687f, 350f, 676f, 350f)
                lineTo(284f, 350f)
                close()
            }
        }.build()
        return _Chess!!
    }

@Suppress("ObjectPropertyName")
private var _Chess: ImageVector? = null
