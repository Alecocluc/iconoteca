package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ToolsPhillips: ImageVector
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
                moveTo(280f, 840f)
                lineTo(280f, 780f)
                lineTo(680f, 780f)
                lineTo(680f, 840f)
                lineTo(280f, 840f)
                close()
                moveTo(280f, 720f)
                lineTo(280f, 320f)
                lineTo(430f, 120f)
                lineTo(530f, 120f)
                lineTo(680f, 320f)
                lineTo(680f, 720f)
                lineTo(280f, 720f)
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
