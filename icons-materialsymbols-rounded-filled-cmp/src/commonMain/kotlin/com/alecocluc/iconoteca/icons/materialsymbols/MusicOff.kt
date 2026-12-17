package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MusicOff: ImageVector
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
                moveTo(785f, 882f)
                lineTo(78f, 176f)
                quadTo(69f, 167f, 69f, 154.5f)
                quadTo(69f, 142f, 78f, 133f)
                quadTo(87f, 124f, 99.5f, 124f)
                quadTo(112f, 124f, 121f, 133f)
                lineTo(828f, 840f)
                quadTo(837f, 849f, 837f, 861f)
                quadTo(837f, 873f, 828f, 882f)
                quadTo(819f, 891f, 806.5f, 891f)
                quadTo(794f, 891f, 785f, 882f)
                close()
                moveTo(546f, 255f)
                lineTo(546f, 401f)
                quadTo(546f, 416f, 536.5f, 423f)
                quadTo(527f, 430f, 516f, 430f)
                quadTo(505f, 430f, 495.5f, 422.5f)
                quadTo(486f, 415f, 486f, 401f)
                lineTo(486f, 150f)
                quadTo(486f, 137f, 494.5f, 128.5f)
                quadTo(503f, 120f, 516f, 120f)
                lineTo(690f, 120f)
                quadTo(703f, 120f, 711.5f, 128.5f)
                quadTo(720f, 137f, 720f, 150f)
                lineTo(720f, 225f)
                quadTo(720f, 238f, 711.5f, 246.5f)
                quadTo(703f, 255f, 690f, 255f)
                lineTo(546f, 255f)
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
