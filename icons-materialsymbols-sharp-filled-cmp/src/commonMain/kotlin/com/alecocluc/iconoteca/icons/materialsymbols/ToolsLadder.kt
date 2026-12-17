package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ToolsLadder: ImageVector
    get() {
        if (_ToolsLadder != null) {
            return _ToolsLadder!!
        }
        _ToolsLadder = ImageVector.Builder(
            name = "ToolsLadder",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188f, 840f)
                lineTo(388f, 120f)
                lineTo(446f, 120f)
                lineTo(410f, 250f)
                lineTo(676f, 250f)
                lineTo(713f, 120f)
                lineTo(771f, 120f)
                lineTo(573f, 840f)
                lineTo(514f, 840f)
                lineTo(549f, 710f)
                lineTo(283f, 710f)
                lineTo(247f, 840f)
                lineTo(188f, 840f)
                close()
                moveTo(355f, 450f)
                lineTo(621f, 450f)
                lineTo(660f, 310f)
                lineTo(394f, 310f)
                lineTo(355f, 450f)
                close()
                moveTo(299f, 650f)
                lineTo(566f, 650f)
                lineTo(605f, 510f)
                lineTo(338f, 510f)
                lineTo(299f, 650f)
                close()
            }
        }.build()
        return _ToolsLadder!!
    }

@Suppress("ObjectPropertyName")
private var _ToolsLadder: ImageVector? = null
