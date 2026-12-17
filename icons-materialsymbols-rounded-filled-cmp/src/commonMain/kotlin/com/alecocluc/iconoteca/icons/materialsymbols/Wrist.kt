package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Wrist: ImageVector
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
                moveTo(248f, 680f)
                lineTo(70f, 680f)
                quadTo(57.25f, 680f, 48.63f, 671.37f)
                quadTo(40f, 662.75f, 40f, 650f)
                lineTo(40f, 310f)
                quadTo(40f, 297.25f, 48.63f, 288.62f)
                quadTo(57.25f, 280f, 70f, 280f)
                lineTo(228f, 280f)
                lineTo(281f, 226f)
                quadTo(293.8f, 213.37f, 310.36f, 206.69f)
                quadTo(326.93f, 200f, 345f, 200f)
                lineTo(770f, 200f)
                quadTo(782.75f, 200f, 791.38f, 208.68f)
                quadTo(800f, 217.35f, 800f, 230.18f)
                quadTo(800f, 243f, 791.38f, 251.5f)
                quadTo(782.75f, 260f, 770f, 260f)
                lineTo(570f, 260f)
                lineTo(570f, 345f)
                lineTo(850f, 345f)
                quadTo(862.75f, 345f, 871.38f, 353.68f)
                quadTo(880f, 362.35f, 880f, 375.18f)
                quadTo(880f, 388f, 871.38f, 396.5f)
                quadTo(862.75f, 405f, 850f, 405f)
                lineTo(570f, 405f)
                lineTo(570f, 495f)
                lineTo(890f, 495f)
                quadTo(902.75f, 495f, 911.38f, 503.68f)
                quadTo(920f, 512.35f, 920f, 525.18f)
                quadTo(920f, 538f, 911.38f, 546.5f)
                quadTo(902.75f, 555f, 890f, 555f)
                lineTo(570f, 555f)
                lineTo(570f, 640f)
                lineTo(810f, 640f)
                quadTo(822.75f, 640f, 831.38f, 648.68f)
                quadTo(840f, 657.35f, 840f, 670.18f)
                quadTo(840f, 683f, 831.38f, 691.5f)
                quadTo(822.75f, 700f, 810f, 700f)
                lineTo(469f, 700f)
                lineTo(488f, 739f)
                quadTo(501f, 765f, 495.5f, 793.5f)
                quadTo(490f, 822f, 470f, 842f)
                lineTo(461f, 851f)
                quadTo(452f, 860f, 440f, 860f)
                quadTo(428f, 860f, 419f, 851f)
                lineTo(248f, 680f)
                close()
            }
        }.build()
        return _Wrist!!
    }

@Suppress("ObjectPropertyName")
private var _Wrist: ImageVector? = null
