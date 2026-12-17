package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.HdrAuto: ImageVector
    get() {
        if (_HdrAuto != null) {
            return _HdrAuto!!
        }
        _HdrAuto = ImageVector.Builder(
            name = "HdrAuto",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(390f, 556f)
                lineTo(570f, 556f)
                lineTo(608f, 654f)
                quadTo(611f, 662f, 618f, 667f)
                quadTo(625f, 672f, 634f, 672f)
                quadTo(649f, 672f, 657f, 660f)
                quadTo(665f, 648f, 660f, 634f)
                lineTo(518f, 263f)
                quadTo(515f, 255f, 507.5f, 249.5f)
                quadTo(500f, 244f, 491f, 244f)
                lineTo(469f, 244f)
                quadTo(460f, 244f, 452.5f, 249.5f)
                quadTo(445f, 255f, 442f, 263f)
                lineTo(300f, 634f)
                quadTo(295f, 648f, 303.5f, 660f)
                quadTo(312f, 672f, 327f, 672f)
                quadTo(336f, 672f, 343f, 667f)
                quadTo(350f, 662f, 353f, 654f)
                lineTo(390f, 556f)
                close()
                moveTo(408f, 507f)
                lineTo(479f, 316f)
                lineTo(481f, 316f)
                lineTo(553f, 507f)
                lineTo(408f, 507f)
                close()
                moveTo(480f, 880f)
                quadTo(395f, 880f, 322f, 849.5f)
                quadTo(249f, 819f, 195f, 765f)
                quadTo(141f, 711f, 110.5f, 638f)
                quadTo(80f, 565f, 80f, 480f)
                quadTo(80f, 396f, 110.5f, 323f)
                quadTo(141f, 250f, 195f, 196f)
                quadTo(249f, 142f, 322f, 111f)
                quadTo(395f, 80f, 480f, 80f)
                quadTo(564f, 80f, 637f, 111f)
                quadTo(710f, 142f, 764f, 196f)
                quadTo(818f, 250f, 849f, 323f)
                quadTo(880f, 396f, 880f, 480f)
                quadTo(880f, 565f, 849f, 638f)
                quadTo(818f, 711f, 764f, 765f)
                quadTo(710f, 819f, 637f, 849.5f)
                quadTo(564f, 880f, 480f, 880f)
                close()
                moveTo(480f, 480f)
                close()
                moveTo(722.5f, 722.5f)
                quadTo(820f, 625f, 820f, 480f)
                quadTo(820f, 335f, 722.5f, 237.5f)
                quadTo(625f, 140f, 480f, 140f)
                quadTo(335f, 140f, 237.5f, 237.5f)
                quadTo(140f, 335f, 140f, 480f)
                quadTo(140f, 625f, 237.5f, 722.5f)
                quadTo(335f, 820f, 480f, 820f)
                quadTo(625f, 820f, 722.5f, 722.5f)
                close()
            }
        }.build()
        return _HdrAuto!!
    }

@Suppress("ObjectPropertyName")
private var _HdrAuto: ImageVector? = null
