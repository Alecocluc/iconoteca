package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.VerticalSplit: ImageVector
    get() {
        if (_VerticalSplit != null) {
            return _VerticalSplit!!
        }
        _VerticalSplit = ImageVector.Builder(
            name = "VerticalSplit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(113f, 593f)
                lineTo(113f, 533f)
                lineTo(442f, 533f)
                lineTo(442f, 593f)
                lineTo(113f, 593f)
                close()
                moveTo(113f, 760f)
                lineTo(113f, 700f)
                lineTo(442f, 700f)
                lineTo(442f, 760f)
                lineTo(113f, 760f)
                close()
                moveTo(113f, 427f)
                lineTo(113f, 367f)
                lineTo(442f, 367f)
                lineTo(442f, 427f)
                lineTo(113f, 427f)
                close()
                moveTo(113f, 260f)
                lineTo(113f, 200f)
                lineTo(442f, 200f)
                lineTo(442f, 260f)
                lineTo(113f, 260f)
                close()
                moveTo(609f, 760f)
                quadTo(584.25f, 760f, 566.63f, 742.37f)
                quadTo(549f, 724.75f, 549f, 700f)
                lineTo(549f, 260f)
                quadTo(549f, 235.25f, 566.63f, 217.62f)
                quadTo(584.25f, 200f, 609f, 200f)
                lineTo(788f, 200f)
                quadTo(812.75f, 200f, 830.38f, 217.62f)
                quadTo(848f, 235.25f, 848f, 260f)
                lineTo(848f, 700f)
                quadTo(848f, 724.75f, 830.38f, 742.37f)
                quadTo(812.75f, 760f, 788f, 760f)
                lineTo(609f, 760f)
                close()
                moveTo(609f, 700f)
                lineTo(788f, 700f)
                lineTo(788f, 260f)
                lineTo(609f, 260f)
                lineTo(609f, 700f)
                close()
                moveTo(699f, 480f)
                close()
            }
        }.build()
        return _VerticalSplit!!
    }

@Suppress("ObjectPropertyName")
private var _VerticalSplit: ImageVector? = null
