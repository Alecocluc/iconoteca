package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ArrowSelectorTool: ImageVector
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
                moveTo(605f, 855f)
                quadTo(586f, 864f, 567f, 857f)
                quadTo(548f, 850f, 539f, 831f)
                lineTo(412f, 559f)
                lineTo(294f, 724f)
                quadTo(281f, 742f, 260.5f, 735f)
                quadTo(240f, 728f, 240f, 706f)
                lineTo(240f, 142f)
                quadTo(240f, 123f, 257f, 115f)
                quadTo(274f, 107f, 289f, 118f)
                lineTo(732f, 466f)
                quadTo(749f, 480f, 741.5f, 500f)
                quadTo(734f, 520f, 713f, 520f)
                lineTo(505f, 520f)
                lineTo(629f, 789f)
                quadTo(638f, 808f, 631f, 827f)
                quadTo(624f, 846f, 605f, 855f)
                close()
                moveTo(409f, 460f)
                close()
            }
        }.build()
        return _ArrowSelectorTool!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSelectorTool: ImageVector? = null
