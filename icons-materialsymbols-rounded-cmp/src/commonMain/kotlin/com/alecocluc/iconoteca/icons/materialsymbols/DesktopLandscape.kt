package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.DesktopLandscape: ImageVector
    get() {
        if (_DesktopLandscape != null) {
            return _DesktopLandscape!!
        }
        _DesktopLandscape = ImageVector.Builder(
            name = "DesktopLandscape",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(270f, 640f)
                lineTo(570f, 640f)
                quadTo(582.75f, 640f, 591.38f, 631.37f)
                quadTo(600f, 622.75f, 600f, 610f)
                lineTo(600f, 470f)
                quadTo(600f, 457.25f, 591.38f, 448.62f)
                quadTo(582.75f, 440f, 570f, 440f)
                lineTo(270f, 440f)
                quadTo(257.25f, 440f, 248.63f, 448.62f)
                quadTo(240f, 457.25f, 240f, 470f)
                lineTo(240f, 610f)
                quadTo(240f, 622.75f, 248.63f, 631.37f)
                quadTo(257.25f, 640f, 270f, 640f)
                close()
                moveTo(366f, 354f)
                quadTo(372f, 360f, 380f, 360f)
                lineTo(660f, 360f)
                quadTo(668f, 360f, 674f, 366f)
                quadTo(680f, 372f, 680f, 380f)
                lineTo(680f, 480f)
                quadTo(680f, 488f, 686f, 494f)
                quadTo(692f, 500f, 700f, 500f)
                quadTo(708f, 500f, 714f, 494f)
                quadTo(720f, 488f, 720f, 480f)
                lineTo(720f, 380f)
                quadTo(720f, 355.25f, 702.38f, 337.62f)
                quadTo(684.75f, 320f, 660f, 320f)
                lineTo(380f, 320f)
                quadTo(372f, 320f, 366f, 326f)
                quadTo(360f, 332f, 360f, 340f)
                quadTo(360f, 348f, 366f, 354f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _DesktopLandscape!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopLandscape: ImageVector? = null
