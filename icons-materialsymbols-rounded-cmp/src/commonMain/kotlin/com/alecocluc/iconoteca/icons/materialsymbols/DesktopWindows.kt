package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.DesktopWindows: ImageVector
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
                moveTo(420f, 780f)
                lineTo(420f, 680f)
                lineTo(140f, 680f)
                quadTo(116f, 680f, 98f, 662f)
                quadTo(80f, 644f, 80f, 620f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 620f)
                quadTo(880f, 644f, 862f, 662f)
                quadTo(844f, 680f, 820f, 680f)
                lineTo(540f, 680f)
                lineTo(540f, 780f)
                lineTo(596f, 780f)
                quadTo(608.75f, 780f, 617.38f, 788.68f)
                quadTo(626f, 797.35f, 626f, 810.18f)
                quadTo(626f, 823f, 617.38f, 831.5f)
                quadTo(608.75f, 840f, 596f, 840f)
                lineTo(364f, 840f)
                quadTo(351.25f, 840f, 342.63f, 831.32f)
                quadTo(334f, 822.65f, 334f, 809.82f)
                quadTo(334f, 797f, 342.63f, 788.5f)
                quadTo(351.25f, 780f, 364f, 780f)
                lineTo(420f, 780f)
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
