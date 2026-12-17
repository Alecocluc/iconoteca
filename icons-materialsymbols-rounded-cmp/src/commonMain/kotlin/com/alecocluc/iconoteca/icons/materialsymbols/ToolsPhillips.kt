package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ToolsPhillips: ImageVector
    get() {
        if (_ToolsPhillips != null) {
            return _ToolsPhillips!!
        }
        _ToolsPhillips = ImageVector.Builder(
            name = "ToolsPhillips",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(310f, 840f)
                quadTo(297f, 840f, 288.5f, 831.5f)
                quadTo(280f, 823f, 280f, 810f)
                quadTo(280f, 797f, 288.5f, 788.5f)
                quadTo(297f, 780f, 310f, 780f)
                lineTo(650f, 780f)
                quadTo(663f, 780f, 671.5f, 788.5f)
                quadTo(680f, 797f, 680f, 810f)
                quadTo(680f, 823f, 671.5f, 831.5f)
                quadTo(663f, 840f, 650f, 840f)
                lineTo(310f, 840f)
                close()
                moveTo(310f, 720f)
                quadTo(297f, 720f, 288.5f, 711.5f)
                quadTo(280f, 703f, 280f, 690f)
                lineTo(280f, 340f)
                quadTo(280f, 330f, 283f, 321f)
                quadTo(286f, 312f, 292f, 304f)
                lineTo(418f, 136f)
                quadTo(424f, 128f, 432f, 124f)
                quadTo(440f, 120f, 450f, 120f)
                lineTo(510f, 120f)
                quadTo(520f, 120f, 528f, 124f)
                quadTo(536f, 128f, 542f, 136f)
                lineTo(668f, 304f)
                quadTo(674f, 312f, 677f, 321f)
                quadTo(680f, 330f, 680f, 340f)
                lineTo(680f, 690f)
                quadTo(680f, 703f, 671.5f, 711.5f)
                quadTo(663f, 720f, 650f, 720f)
                lineTo(310f, 720f)
                close()
                moveTo(340f, 660f)
                lineTo(620f, 660f)
                lineTo(620f, 549f)
                lineTo(480f, 409f)
                lineTo(340f, 549f)
                lineTo(340f, 660f)
                close()
                moveTo(340f, 464f)
                lineTo(450f, 354f)
                lineTo(450f, 193f)
                lineTo(340f, 340f)
                lineTo(340f, 464f)
                close()
                moveTo(620f, 464f)
                lineTo(620f, 340f)
                lineTo(510f, 193f)
                lineTo(510f, 354f)
                lineTo(620f, 464f)
                close()
                moveTo(620f, 660f)
                lineTo(340f, 660f)
                lineTo(620f, 660f)
                close()
            }
        }.build()
        return _ToolsPhillips!!
    }

@Suppress("ObjectPropertyName")
private var _ToolsPhillips: ImageVector? = null
