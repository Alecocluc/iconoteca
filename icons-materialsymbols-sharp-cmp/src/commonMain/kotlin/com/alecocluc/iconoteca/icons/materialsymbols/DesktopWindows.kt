package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DesktopWindows: ImageVector
    get() {
        if (_DesktopWindows != null) {
            return _DesktopWindows!!
        }
        _DesktopWindows = ImageVector.Builder(
            name = "DesktopWindows",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(334f, 840f)
                lineTo(334f, 780f)
                lineTo(420f, 780f)
                lineTo(420f, 680f)
                lineTo(80f, 680f)
                lineTo(80f, 120f)
                lineTo(880f, 120f)
                lineTo(880f, 680f)
                lineTo(540f, 680f)
                lineTo(540f, 780f)
                lineTo(626f, 780f)
                lineTo(626f, 840f)
                lineTo(334f, 840f)
                close()
                moveTo(140f, 620f)
                lineTo(820f, 620f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 620f)
                close()
                moveTo(140f, 620f)
                lineTo(140f, 180f)
                lineTo(140f, 620f)
                close()
            }
        }.build()
        return _DesktopWindows!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopWindows: ImageVector? = null
