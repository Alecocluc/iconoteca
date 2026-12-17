package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Signpost: ImageVector
    get() {
        if (_Signpost != null) {
            return _Signpost!!
        }
        _Signpost = ImageVector.Builder(
            name = "Signpost",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 850f)
                lineTo(450f, 690f)
                lineTo(255f, 690f)
                quadTo(242.56f, 690f, 231.28f, 685f)
                quadTo(220f, 680f, 212f, 672f)
                lineTo(141f, 601f)
                quadTo(132f, 592f, 132f, 580f)
                quadTo(132f, 568f, 141f, 559f)
                lineTo(212f, 488f)
                quadTo(220f, 480f, 231.28f, 475f)
                quadTo(242.56f, 470f, 255f, 470f)
                lineTo(450f, 470f)
                lineTo(450f, 380f)
                lineTo(190f, 380f)
                quadTo(177.25f, 380f, 168.63f, 371.37f)
                quadTo(160f, 362.75f, 160f, 350f)
                lineTo(160f, 190f)
                quadTo(160f, 177.25f, 168.63f, 168.62f)
                quadTo(177.25f, 160f, 190f, 160f)
                lineTo(450f, 160f)
                lineTo(450f, 110f)
                quadTo(450f, 97.25f, 458.68f, 88.62f)
                quadTo(467.35f, 80f, 480.18f, 80f)
                quadTo(493f, 80f, 501.5f, 88.62f)
                quadTo(510f, 97.25f, 510f, 110f)
                lineTo(510f, 160f)
                lineTo(705f, 160f)
                quadTo(717.44f, 160f, 728.72f, 165f)
                quadTo(740f, 170f, 748f, 178f)
                lineTo(819f, 249f)
                quadTo(828f, 258f, 828f, 270f)
                quadTo(828f, 282f, 819f, 291f)
                lineTo(748f, 362f)
                quadTo(740f, 370f, 728.72f, 375f)
                quadTo(717.44f, 380f, 705f, 380f)
                lineTo(510f, 380f)
                lineTo(510f, 470f)
                lineTo(770f, 470f)
                quadTo(782.75f, 470f, 791.38f, 478.62f)
                quadTo(800f, 487.25f, 800f, 500f)
                lineTo(800f, 660f)
                quadTo(800f, 672.75f, 791.38f, 681.37f)
                quadTo(782.75f, 690f, 770f, 690f)
                lineTo(510f, 690f)
                lineTo(510f, 850f)
                quadTo(510f, 862.75f, 501.32f, 871.37f)
                quadTo(492.65f, 880f, 479.82f, 880f)
                quadTo(467f, 880f, 458.5f, 871.37f)
                quadTo(450f, 862.75f, 450f, 850f)
                close()
                moveTo(220f, 320f)
                lineTo(705f, 320f)
                lineTo(755f, 270f)
                lineTo(705f, 220f)
                lineTo(220f, 220f)
                lineTo(220f, 320f)
                close()
                moveTo(255f, 630f)
                lineTo(740f, 630f)
                lineTo(740f, 530f)
                lineTo(255f, 530f)
                lineTo(205f, 580f)
                lineTo(255f, 630f)
                close()
                moveTo(220f, 320f)
                lineTo(220f, 220f)
                lineTo(220f, 320f)
                close()
                moveTo(740f, 630f)
                lineTo(740f, 530f)
                lineTo(740f, 630f)
                close()
            }
        }.build()
        return _Signpost!!
    }

@Suppress("ObjectPropertyName")
private var _Signpost: ImageVector? = null
