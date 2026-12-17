package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.WifiProxy: ImageVector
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
                moveTo(480f, 840f)
                lineTo(0f, 360f)
                quadTo(99f, 266f, 221f, 213f)
                quadTo(343f, 160f, 480f, 160f)
                quadTo(617f, 160f, 739f, 213f)
                quadTo(861f, 266f, 960f, 360f)
                lineTo(827f, 493f)
                quadTo(810f, 487f, 792f, 484f)
                quadTo(774f, 481f, 756f, 482f)
                quadTo(671f, 484f, 611f, 544f)
                quadTo(551f, 604f, 549f, 689f)
                quadTo(548f, 707f, 551f, 725f)
                quadTo(554f, 743f, 560f, 760f)
                lineTo(480f, 840f)
                close()
                moveTo(640f, 840f)
                lineTo(640f, 560f)
                lineTo(810f, 560f)
                lineTo(810f, 670f)
                lineTo(920f, 670f)
                lineTo(920f, 840f)
                lineTo(640f, 840f)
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
                moveTo(700f, 780f)
                lineTo(750f, 780f)
                lineTo(750f, 730f)
                lineTo(700f, 730f)
                lineTo(700f, 780f)
                close()
            }
        }.build()
        return _WifiProxy!!
    }

@Suppress("ObjectPropertyName")
private var _WifiProxy: ImageVector? = null
