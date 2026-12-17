package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ArrowSelectorTool: ImageVector
    get() {
        if (_ArrowSelectorTool != null) {
            return _ArrowSelectorTool!!
        }
        _ArrowSelectorTool = ImageVector.Builder(
            name = "ArrowSelectorTool",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(300f, 613f)
                lineTo(409f, 460f)
                lineTo(627f, 460f)
                lineTo(300f, 203f)
                lineTo(300f, 613f)
                close()
                moveTo(560f, 876f)
                lineTo(412f, 559f)
                lineTo(240f, 800f)
                lineTo(240f, 80f)
                lineTo(800f, 520f)
                lineTo(505f, 520f)
                lineTo(650f, 834f)
                lineTo(560f, 876f)
                close()
                moveTo(409f, 460f)
                close()
            }
        }.build()
        return _ArrowSelectorTool!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSelectorTool: ImageVector? = null
