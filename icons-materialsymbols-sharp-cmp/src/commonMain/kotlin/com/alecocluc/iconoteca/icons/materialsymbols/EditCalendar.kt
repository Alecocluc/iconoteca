package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.EditCalendar: ImageVector
    get() {
        if (_EditCalendar != null) {
            return _EditCalendar!!
        }
        _EditCalendar = ImageVector.Builder(
            name = "EditCalendar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 880f)
                lineTo(120f, 140f)
                lineTo(245f, 140f)
                lineTo(245f, 80f)
                lineTo(310f, 80f)
                lineTo(310f, 140f)
                lineTo(650f, 140f)
                lineTo(650f, 80f)
                lineTo(715f, 80f)
                lineTo(715f, 140f)
                lineTo(840f, 140f)
                lineTo(840f, 460f)
                lineTo(780f, 460f)
                lineTo(780f, 390f)
                lineTo(180f, 390f)
                lineTo(180f, 820f)
                lineTo(500f, 820f)
                lineTo(500f, 880f)
                lineTo(120f, 880f)
                close()
                moveTo(180f, 330f)
                lineTo(780f, 330f)
                lineTo(780f, 200f)
                lineTo(180f, 200f)
                lineTo(180f, 330f)
                close()
                moveTo(180f, 330f)
                lineTo(180f, 200f)
                lineTo(180f, 330f)
                close()
                moveTo(560f, 880f)
                lineTo(560f, 757f)
                lineTo(823f, 495f)
                lineTo(945f, 617f)
                lineTo(683f, 880f)
                lineTo(560f, 880f)
                close()
                moveTo(860f, 617f)
                lineTo(823f, 580f)
                lineTo(860f, 617f)
                close()
                moveTo(620f, 820f)
                lineTo(658f, 820f)
                lineTo(779f, 698f)
                lineTo(761f, 679f)
                lineTo(742f, 661f)
                lineTo(620f, 782f)
                lineTo(620f, 820f)
                close()
                moveTo(761f, 679f)
                lineTo(742f, 661f)
                lineTo(779f, 698f)
                lineTo(761f, 679f)
                close()
            }
        }.build()
        return _EditCalendar!!
    }

@Suppress("ObjectPropertyName")
private var _EditCalendar: ImageVector? = null
