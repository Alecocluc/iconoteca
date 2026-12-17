package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.WifiHome: ImageVector
    get() {
        if (_WifiHome != null) {
            return _WifiHome!!
        }
        _WifiHome = ImageVector.Builder(
            name = "WifiHome",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 800f)
                lineTo(160f, 399f)
                lineTo(76f, 463f)
                lineTo(40f, 415f)
                lineTo(480f, 80f)
                lineTo(920f, 416f)
                lineTo(884f, 463f)
                lineTo(800f, 399f)
                lineTo(800f, 472f)
                quadTo(781f, 466f, 761f, 463f)
                quadTo(741f, 460f, 720f, 460f)
                quadTo(611.36f, 460f, 535.68f, 535.68f)
                quadTo(460f, 611.36f, 460f, 720f)
                quadTo(460f, 740.33f, 463f, 760.67f)
                quadTo(466f, 781f, 472f, 800f)
                lineTo(160f, 800f)
                close()
                moveTo(700f, 920f)
                lineTo(540f, 920f)
                lineTo(540f, 860f)
                lineTo(597f, 860f)
                quadTo(571f, 833f, 555.5f, 797f)
                quadTo(540f, 761f, 540f, 720f)
                quadTo(540f, 648f, 585.5f, 593f)
                quadTo(631f, 538f, 700f, 524f)
                lineTo(700f, 586f)
                quadTo(656f, 599f, 628f, 635.5f)
                quadTo(600f, 672f, 600f, 720f)
                quadTo(600f, 749f, 610.5f, 774f)
                quadTo(621f, 799f, 640f, 818f)
                lineTo(640f, 760f)
                lineTo(700f, 760f)
                lineTo(700f, 920f)
                close()
                moveTo(760f, 916f)
                lineTo(760f, 854f)
                quadTo(805f, 840f, 832.5f, 803.5f)
                quadTo(860f, 767f, 860f, 720f)
                quadTo(860f, 691f, 849.5f, 666f)
                quadTo(839f, 641f, 820f, 622f)
                lineTo(820f, 680f)
                lineTo(760f, 680f)
                lineTo(760f, 520f)
                lineTo(920f, 520f)
                lineTo(920f, 580f)
                lineTo(863f, 580f)
                quadTo(889f, 607f, 904.5f, 643f)
                quadTo(920f, 679f, 920f, 720f)
                quadTo(920f, 792f, 874.5f, 847f)
                quadTo(829f, 902f, 760f, 916f)
                close()
            }
        }.build()
        return _WifiHome!!
    }

@Suppress("ObjectPropertyName")
private var _WifiHome: ImageVector? = null
