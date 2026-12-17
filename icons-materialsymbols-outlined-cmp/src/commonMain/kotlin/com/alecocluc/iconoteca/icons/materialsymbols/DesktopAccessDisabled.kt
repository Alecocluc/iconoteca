package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.DesktopAccessDisabled: ImageVector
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
                moveTo(140f, 120f)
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
                lineTo(140f, 720f)
                quadTo(116f, 720f, 98f, 702f)
                quadTo(80f, 684f, 80f, 660f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98.5f, 138f)
                quadTo(117f, 120f, 140f, 120f)
                close()
                moveTo(825f, 719f)
                lineTo(766f, 660f)
                lineTo(821f, 660f)
                lineTo(821f, 180f)
                lineTo(285f, 180f)
                lineTo(225f, 120f)
                lineTo(821f, 120f)
                quadTo(844f, 120f, 862.5f, 138.5f)
                quadTo(881f, 157f, 881f, 180f)
                lineTo(881f, 660f)
                quadTo(881f, 683.64f, 864.5f, 701.82f)
                quadTo(848f, 720f, 825f, 719f)
                close()
                moveTo(526f, 420f)
                close()
                moveTo(368f, 433f)
                close()
            }
        }.build()
        return _DesktopAccessDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopAccessDisabled: ImageVector? = null
