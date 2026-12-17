package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DesktopAccessDisabled: ImageVector
    get() {
        if (_DesktopAccessDisabled != null) {
            return _DesktopAccessDisabled!!
        }
        _DesktopAccessDisabled = ImageVector.Builder(
            name = "DesktopAccessDisabled",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 720f)
                lineTo(80f, 120f)
                lineTo(140f, 120f)
                lineTo(200f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 660f)
                lineTo(595f, 660f)
                lineTo(28f, 94f)
                lineTo(71f, 51f)
                lineTo(861f, 840f)
                lineTo(818f, 883f)
                lineTo(655f, 720f)
                lineTo(540f, 720f)
                lineTo(540f, 820f)
                lineTo(626f, 820f)
                lineTo(626f, 880f)
                lineTo(334f, 880f)
                lineTo(334f, 820f)
                lineTo(420f, 820f)
                lineTo(420f, 720f)
                lineTo(80f, 720f)
                close()
                moveTo(825f, 720f)
                lineTo(765f, 660f)
                lineTo(821f, 660f)
                lineTo(821f, 180f)
                lineTo(285f, 180f)
                lineTo(225f, 120f)
                lineTo(881f, 120f)
                lineTo(881f, 720f)
                lineTo(825f, 720f)
                close()
                moveTo(355f, 420f)
                close()
                moveTo(525f, 420f)
                close()
            }
        }.build()
        return _DesktopAccessDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopAccessDisabled: ImageVector? = null
