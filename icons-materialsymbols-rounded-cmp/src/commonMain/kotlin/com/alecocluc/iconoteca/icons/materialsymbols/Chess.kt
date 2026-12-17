package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Chess: ImageVector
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
                moveTo(180f, 820f)
                lineTo(780f, 820f)
                lineTo(780f, 700f)
                lineTo(180f, 700f)
                lineTo(180f, 820f)
                close()
                moveTo(312f, 640f)
                lineTo(648f, 640f)
                lineTo(624f, 470f)
                lineTo(336f, 470f)
                lineTo(312f, 640f)
                close()
                moveTo(150f, 880f)
                quadTo(137.25f, 880f, 128.63f, 871.37f)
                quadTo(120f, 862.75f, 120f, 850f)
                lineTo(120f, 700f)
                quadTo(120f, 675.25f, 137.63f, 657.62f)
                quadTo(155.25f, 640f, 180f, 640f)
                lineTo(252f, 640f)
                lineTo(276f, 470f)
                lineTo(200f, 470f)
                quadTo(187.25f, 470f, 178.63f, 461.32f)
                quadTo(170f, 452.65f, 170f, 439.82f)
                quadTo(170f, 427f, 178.63f, 418.5f)
                quadTo(187.25f, 410f, 200f, 410f)
                lineTo(760f, 410f)
                quadTo(772.75f, 410f, 781.38f, 418.68f)
                quadTo(790f, 427.35f, 790f, 440.18f)
                quadTo(790f, 453f, 781.38f, 461.5f)
                quadTo(772.75f, 470f, 760f, 470f)
                lineTo(684f, 470f)
                lineTo(708f, 640f)
                lineTo(780f, 640f)
                quadTo(804.75f, 640f, 822.38f, 657.62f)
                quadTo(840f, 675.25f, 840f, 700f)
                lineTo(840f, 850f)
                quadTo(840f, 862.75f, 831.38f, 871.37f)
                quadTo(822.75f, 880f, 810f, 880f)
                lineTo(150f, 880f)
                close()
                moveTo(490.75f, 93f)
                quadTo(496f, 95f, 501f, 99f)
                quadTo(528f, 121f, 557f, 132f)
                quadTo(586f, 143f, 617f, 143f)
                quadTo(641f, 143f, 665.5f, 136.5f)
                quadTo(690f, 130f, 713f, 116f)
                quadTo(720f, 112f, 726.5f, 112f)
                quadTo(733f, 112f, 738f, 116f)
                quadTo(743f, 120f, 746f, 125.67f)
                quadTo(749f, 131.33f, 747f, 138f)
                lineTo(687f, 410f)
                lineTo(625f, 410f)
                lineTo(671f, 197f)
                quadTo(655f, 200f, 640.5f, 202f)
                quadTo(626f, 204f, 612f, 204f)
                quadTo(576f, 204f, 543f, 193.5f)
                quadTo(510f, 183f, 480f, 163f)
                quadTo(450f, 183f, 417f, 193.5f)
                quadTo(384f, 204f, 348f, 204f)
                quadTo(334f, 204f, 319.5f, 202f)
                quadTo(305f, 200f, 289f, 197f)
                lineTo(335f, 410f)
                lineTo(273f, 410f)
                lineTo(213f, 138f)
                quadTo(211f, 130.93f, 214f, 125.46f)
                quadTo(217f, 120f, 222.11f, 115.91f)
                quadTo(227.22f, 111.82f, 233.61f, 111.41f)
                quadTo(240f, 111f, 247f, 116f)
                quadTo(270f, 129f, 294.5f, 136f)
                quadTo(319f, 143f, 343f, 143f)
                quadTo(374f, 143f, 403f, 132f)
                quadTo(432f, 121f, 459f, 99f)
                quadTo(463.87f, 95f, 469.43f, 93f)
                quadTo(475f, 91f, 480.25f, 91f)
                quadTo(485.5f, 91f, 490.75f, 93f)
                close()
                moveTo(480f, 470f)
                close()
                moveTo(480f, 410f)
                close()
                moveTo(480f, 820f)
                close()
            }
        }.build()
        return _Chess!!
    }

@Suppress("ObjectPropertyName")
private var _Chess: ImageVector? = null
