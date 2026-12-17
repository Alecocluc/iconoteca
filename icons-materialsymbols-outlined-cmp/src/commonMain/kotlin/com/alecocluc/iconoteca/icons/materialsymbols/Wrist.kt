package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Wrist: ImageVector
    get() {
        if (_Wrist != null) {
            return _Wrist!!
        }
        _Wrist = ImageVector.Builder(
            name = "Wrist",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 872f)
                lineTo(248f, 680f)
                lineTo(40f, 680f)
                lineTo(40f, 620f)
                lineTo(272f, 620f)
                lineTo(440f, 787f)
                lineTo(369f, 640f)
                lineTo(810f, 640f)
                quadTo(822.75f, 640f, 831.38f, 648.68f)
                quadTo(840f, 657.35f, 840f, 670.18f)
                quadTo(840f, 683f, 831.38f, 691.5f)
                quadTo(822.75f, 700f, 810f, 700f)
                lineTo(465f, 700f)
                lineTo(484f, 739f)
                quadTo(497f, 765f, 493.5f, 793.5f)
                quadTo(490f, 822f, 470f, 842f)
                lineTo(440f, 872f)
                close()
                moveTo(40f, 340f)
                lineTo(40f, 280f)
                lineTo(228f, 280f)
                lineTo(281f, 226f)
                quadTo(293.8f, 213.37f, 310.36f, 206.69f)
                quadTo(326.93f, 200f, 345f, 200f)
                lineTo(770f, 200f)
                quadTo(782.75f, 200f, 791.38f, 208.68f)
                quadTo(800f, 217.35f, 800f, 230.18f)
                quadTo(800f, 243f, 791.38f, 251.5f)
                quadTo(782.75f, 260f, 770f, 260f)
                lineTo(353f, 260f)
                quadTo(343.18f, 260f, 334.59f, 264f)
                quadTo(326f, 268f, 318f, 275f)
                lineTo(252f, 340f)
                lineTo(40f, 340f)
                close()
                moveTo(40f, 480f)
                close()
                moveTo(570f, 555f)
                lineTo(570f, 495f)
                lineTo(890f, 495f)
                quadTo(903f, 495f, 911.5f, 503.68f)
                quadTo(920f, 512.35f, 920f, 525.18f)
                quadTo(920f, 538f, 911.38f, 546.5f)
                quadTo(902.75f, 555f, 890f, 555f)
                lineTo(570f, 555f)
                close()
                moveTo(570f, 405f)
                lineTo(570f, 345f)
                lineTo(850f, 345f)
                quadTo(863f, 345f, 871.5f, 353.68f)
                quadTo(880f, 362.35f, 880f, 375.18f)
                quadTo(880f, 388f, 871.38f, 396.5f)
                quadTo(862.75f, 405f, 850f, 405f)
                lineTo(570f, 405f)
                close()
            }
        }.build()
        return _Wrist!!
    }

@Suppress("ObjectPropertyName")
private var _Wrist: ImageVector? = null
