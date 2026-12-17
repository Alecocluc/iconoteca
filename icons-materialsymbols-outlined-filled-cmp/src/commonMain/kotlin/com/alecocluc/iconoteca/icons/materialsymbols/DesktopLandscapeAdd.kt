package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DesktopLandscapeAdd: ImageVector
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
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 551f)
                quadTo(856f, 536f, 828f, 528f)
                quadTo(800f, 520f, 770f, 520f)
                quadTo(757f, 520f, 744.5f, 521.5f)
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
                quadTo(570f, 660f, 565f, 683f)
                quadTo(560f, 706f, 560f, 730f)
                quadTo(560f, 749f, 563f, 766f)
                quadTo(566f, 783f, 572f, 800f)
                lineTo(140f, 800f)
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
