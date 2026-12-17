package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.WifiProxy: ImageVector
    get() {
        if (_WifiProxy != null) {
            return _WifiProxy!!
        }
        _WifiProxy = ImageVector.Builder(
            name = "WifiProxy",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(700f, 780f)
                lineTo(750f, 780f)
                lineTo(750f, 730f)
                lineTo(700f, 730f)
                lineTo(700f, 780f)
                close()
                moveTo(700f, 670f)
                lineTo(750f, 670f)
                lineTo(750f, 620f)
                lineTo(700f, 620f)
                lineTo(700f, 670f)
                close()
                moveTo(810f, 780f)
                lineTo(860f, 780f)
                lineTo(860f, 730f)
                lineTo(810f, 730f)
                lineTo(810f, 780f)
                close()
                moveTo(640f, 840f)
                lineTo(640f, 560f)
                lineTo(810f, 560f)
                lineTo(810f, 670f)
                lineTo(920f, 670f)
                lineTo(920f, 840f)
                lineTo(640f, 840f)
                close()
                moveTo(480f, 840f)
                lineTo(0f, 360f)
                quadTo(99f, 266f, 221f, 213f)
                quadTo(343f, 160f, 480f, 160f)
                quadTo(617f, 160f, 739f, 213f)
                quadTo(861f, 266f, 960f, 360f)
                lineTo(840f, 481f)
                lineTo(819.5f, 460.5f)
                lineTo(799f, 440f)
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
        return _WifiProxy!!
    }

@Suppress("ObjectPropertyName")
private var _WifiProxy: ImageVector? = null
