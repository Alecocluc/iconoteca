package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ToolsLadder: ImageVector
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
                moveTo(224f, 840f)
                quadTo(210f, 840f, 202f, 829f)
                quadTo(194f, 818f, 198f, 804f)
                lineTo(382f, 141f)
                quadTo(385f, 131f, 392f, 125.5f)
                quadTo(399f, 120f, 409f, 120f)
                quadTo(423f, 120f, 431.5f, 131f)
                quadTo(440f, 142f, 436f, 156f)
                lineTo(410f, 250f)
                lineTo(676f, 250f)
                lineTo(707f, 141f)
                quadTo(710f, 131f, 717.5f, 125.5f)
                quadTo(725f, 120f, 735f, 120f)
                quadTo(749f, 120f, 757f, 131f)
                quadTo(765f, 142f, 761f, 156f)
                lineTo(578f, 819f)
                quadTo(576f, 829f, 568.5f, 834.5f)
                quadTo(561f, 840f, 551f, 840f)
                quadTo(537f, 840f, 528.5f, 829f)
                quadTo(520f, 818f, 524f, 804f)
                lineTo(549f, 710f)
                lineTo(283f, 710f)
                lineTo(252f, 819f)
                quadTo(250f, 829f, 242f, 834.5f)
                quadTo(234f, 840f, 224f, 840f)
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
