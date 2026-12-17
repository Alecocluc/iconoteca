package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DesktopPortrait: ImageVector
    get() {
        if (_DesktopPortrait != null) {
            return _DesktopPortrait!!
        }
        _DesktopPortrait = ImageVector.Builder(
            name = "DesktopPortrait",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 720f)
                lineTo(640f, 720f)
                lineTo(640f, 360f)
                lineTo(440f, 360f)
                lineTo(440f, 720f)
                close()
                moveTo(320f, 600f)
                lineTo(360f, 600f)
                lineTo(360f, 280f)
                lineTo(500f, 280f)
                lineTo(500f, 240f)
                lineTo(320f, 240f)
                lineTo(320f, 600f)
                close()
                moveTo(800f, 880f)
                lineTo(160f, 880f)
                lineTo(160f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 880f)
                close()
                moveTo(740f, 820f)
                lineTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                close()
                moveTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(740f, 140f)
                close()
            }
        }.build()
        return _DesktopPortrait!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopPortrait: ImageVector? = null
