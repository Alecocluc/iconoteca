package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.RiceBowl: ImageVector
    get() {
        if (_RiceBowl != null) {
            return _RiceBowl!!
        }
        _RiceBowl = ImageVector.Builder(
            name = "RiceBowl",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(350f, 880f)
                quadTo(337.25f, 880f, 328.63f, 871.37f)
                quadTo(320f, 862.75f, 320f, 850f)
                lineTo(320f, 810f)
                quadTo(215f, 768f, 147.5f, 680f)
                quadTo(80f, 592f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197f, 197f)
                quadTo(251f, 143f, 324f, 111.5f)
                quadTo(397f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 592f, 812.5f, 680f)
                quadTo(745f, 768f, 640f, 810f)
                lineTo(640f, 850f)
                quadTo(640f, 862.75f, 631.38f, 871.37f)
                quadTo(622.75f, 880f, 610f, 880f)
                lineTo(350f, 880f)
                close()
                moveTo(390f, 481f)
                lineTo(570f, 481f)
                lineTo(570f, 152f)
                quadTo(547.67f, 146f, 525.33f, 143f)
                quadTo(503f, 140f, 480.25f, 140f)
                quadTo(457.5f, 140f, 434.75f, 143f)
                quadTo(412f, 146f, 390f, 152f)
                lineTo(390f, 481f)
                close()
                moveTo(140f, 481f)
                lineTo(330f, 481f)
                lineTo(330f, 175f)
                quadTo(242f, 218f, 191f, 300.5f)
                quadTo(140f, 383f, 140f, 481f)
                close()
                moveTo(630f, 481f)
                lineTo(820f, 481f)
                quadTo(820f, 383f, 769f, 300.5f)
                quadTo(718f, 218f, 630f, 175f)
                lineTo(630f, 481f)
                close()
                moveTo(380f, 820f)
                lineTo(580f, 820f)
                lineTo(580f, 769f)
                quadTo(659f, 735f, 723.5f, 679f)
                quadTo(788f, 623f, 811f, 541f)
                lineTo(149f, 541f)
                quadTo(172f, 623f, 236.5f, 679f)
                quadTo(301f, 735f, 380f, 768.77f)
                lineTo(380f, 820f)
                close()
                moveTo(380f, 820f)
                lineTo(580f, 820f)
                lineTo(380f, 820f)
                close()
            }
        }.build()
        return _RiceBowl!!
    }

@Suppress("ObjectPropertyName")
private var _RiceBowl: ImageVector? = null
