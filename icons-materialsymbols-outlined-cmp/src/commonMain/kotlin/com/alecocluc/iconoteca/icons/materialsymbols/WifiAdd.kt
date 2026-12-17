package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.WifiAdd: ImageVector
    get() {
        if (_WifiAdd != null) {
            return _WifiAdd!!
        }
        _WifiAdd = ImageVector.Builder(
            name = "WifiAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(740f, 840f)
                lineTo(740f, 720f)
                lineTo(620f, 720f)
                lineTo(620f, 660f)
                lineTo(740f, 660f)
                lineTo(740f, 540f)
                lineTo(800f, 540f)
                lineTo(800f, 660f)
                lineTo(920f, 660f)
                lineTo(920f, 720f)
                lineTo(800f, 720f)
                lineTo(800f, 840f)
                lineTo(740f, 840f)
                close()
                moveTo(480f, 840f)
                lineTo(0f, 360f)
                quadTo(99f, 266f, 221f, 213f)
                quadTo(343f, 160f, 480f, 160f)
                quadTo(617f, 160f, 739f, 213f)
                quadTo(861f, 266f, 960f, 360f)
                lineTo(825f, 495f)
                lineTo(804.5f, 474.5f)
                lineTo(784f, 454f)
                lineTo(872f, 366f)
                quadTo(785f, 298f, 687.5f, 259f)
                quadTo(590f, 220f, 480f, 220f)
                quadTo(370f, 220f, 272.5f, 259f)
                quadTo(175f, 298f, 88f, 366f)
                lineTo(480f, 758f)
                lineTo(540f, 698f)
                lineTo(560.5f, 718.5f)
                lineTo(581f, 739f)
                lineTo(480f, 840f)
                close()
                moveTo(480f, 489f)
                close()
            }
        }.build()
        return _WifiAdd!!
    }

@Suppress("ObjectPropertyName")
private var _WifiAdd: ImageVector? = null
