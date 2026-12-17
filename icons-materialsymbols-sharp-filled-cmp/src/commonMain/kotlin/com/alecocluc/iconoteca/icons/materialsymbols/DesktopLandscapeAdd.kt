package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.DesktopLandscapeAdd: ImageVector
    get() {
        if (_DesktopLandscapeAdd != null) {
            return _DesktopLandscapeAdd!!
        }
        _DesktopLandscapeAdd = ImageVector.Builder(
            name = "DesktopLandscapeAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 551f)
                quadTo(855.97f, 536f, 827.77f, 528f)
                quadTo(799.58f, 520f, 770f, 520f)
                quadTo(756.52f, 520f, 744.26f, 521.5f)
                quadTo(732f, 523f, 720f, 526f)
                lineTo(720f, 320f)
                lineTo(360f, 320f)
                lineTo(360f, 360f)
                lineTo(680f, 360f)
                lineTo(680f, 540f)
                quadTo(656f, 551f, 636f, 568.5f)
                quadTo(616f, 586f, 600f, 607f)
                lineTo(600f, 440f)
                lineTo(240f, 440f)
                lineTo(240f, 640f)
                lineTo(580f, 640f)
                quadTo(570f, 660f, 565f, 683.15f)
                quadTo(560f, 706.29f, 560f, 730f)
                quadTo(560f, 748.61f, 562.77f, 765.89f)
                quadTo(565.54f, 783.16f, 572f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(740f, 880f)
                lineTo(740f, 760f)
                lineTo(620f, 760f)
                lineTo(620f, 700f)
                lineTo(740f, 700f)
                lineTo(740f, 580f)
                lineTo(800f, 580f)
                lineTo(800f, 700f)
                lineTo(920f, 700f)
                lineTo(920f, 760f)
                lineTo(800f, 760f)
                lineTo(800f, 880f)
                lineTo(740f, 880f)
                close()
            }
        }.build()
        return _DesktopLandscapeAdd!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopLandscapeAdd: ImageVector? = null
