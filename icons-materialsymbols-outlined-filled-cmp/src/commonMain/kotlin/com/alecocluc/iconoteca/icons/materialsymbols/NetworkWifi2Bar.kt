package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NetworkWifi2Bar: ImageVector
    get() {
        if (_NetworkWifi2Bar != null) {
            return _NetworkWifi2Bar!!
        }
        _NetworkWifi2Bar = ImageVector.Builder(
            name = "NetworkWifi2Bar",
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
                quadTo(97f, 267f, 220f, 213.5f)
                quadTo(343f, 160f, 480f, 160f)
                quadTo(617f, 160f, 740f, 213.5f)
                quadTo(863f, 267f, 960f, 360f)
                lineTo(480f, 840f)
                close()
                moveTo(273f, 551f)
                quadTo(318f, 516f, 369.5f, 496f)
                quadTo(421f, 476f, 480f, 476f)
                quadTo(539f, 476f, 590.5f, 496f)
                quadTo(642f, 516f, 687f, 551f)
                lineTo(872f, 366f)
                quadTo(785f, 298f, 687.5f, 259f)
                quadTo(590f, 220f, 480f, 220f)
                quadTo(370f, 220f, 272.5f, 259f)
                quadTo(175f, 298f, 88f, 366f)
                lineTo(273f, 551f)
                close()
            }
        }.build()
        return _NetworkWifi2Bar!!
    }

@Suppress("ObjectPropertyName")
private var _NetworkWifi2Bar: ImageVector? = null
