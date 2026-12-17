package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MusicOff: ImageVector
    get() {
        if (_MusicOff != null) {
            return _MusicOff!!
        }
        _MusicOff = ImageVector.Builder(
            name = "MusicOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(806f, 904f)
                lineTo(57f, 155f)
                lineTo(100f, 112f)
                lineTo(849f, 861f)
                lineTo(806f, 904f)
                close()
                moveTo(546f, 473f)
                lineTo(486f, 413f)
                lineTo(486f, 120f)
                lineTo(720f, 120f)
                lineTo(720f, 255f)
                lineTo(546f, 255f)
                lineTo(546f, 473f)
                close()
                moveTo(396f, 840f)
                quadTo(333f, 840f, 289.5f, 796.5f)
                quadTo(246f, 753f, 246f, 690f)
                quadTo(246f, 627f, 289.5f, 583.5f)
                quadTo(333f, 540f, 396f, 540f)
                quadTo(424f, 540f, 446.5f, 548f)
                quadTo(469f, 556f, 486f, 570f)
                lineTo(486f, 498f)
                lineTo(546f, 558f)
                lineTo(546f, 690f)
                quadTo(546f, 753f, 502.5f, 796.5f)
                quadTo(459f, 840f, 396f, 840f)
                close()
            }
        }.build()
        return _MusicOff!!
    }

@Suppress("ObjectPropertyName")
private var _MusicOff: ImageVector? = null
