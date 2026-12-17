package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DesktopLandscapeAdd: ImageVector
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
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(240f, 640f)
                lineTo(240f, 440f)
                lineTo(600f, 440f)
                lineTo(600f, 640f)
                lineTo(240f, 640f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 520f)
                lineTo(820f, 520f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(560f, 740f)
                lineTo(560f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(680f, 520f)
                lineTo(680f, 360f)
                lineTo(360f, 360f)
                lineTo(360f, 320f)
                lineTo(720f, 320f)
                lineTo(720f, 520f)
                lineTo(680f, 520f)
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
