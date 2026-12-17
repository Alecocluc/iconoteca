package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DesktopLandscape: ImageVector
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
                moveTo(240f, 640f)
                lineTo(600f, 640f)
                lineTo(600f, 440f)
                lineTo(240f, 440f)
                lineTo(240f, 640f)
                close()
                moveTo(680f, 500f)
                lineTo(720f, 500f)
                lineTo(720f, 320f)
                lineTo(360f, 320f)
                lineTo(360f, 360f)
                lineTo(680f, 360f)
                lineTo(680f, 500f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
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
