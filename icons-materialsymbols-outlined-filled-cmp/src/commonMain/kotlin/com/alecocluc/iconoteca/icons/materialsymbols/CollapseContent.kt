package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CollapseContent: ImageVector
    get() {
        if (_CollapseContent != null) {
            return _CollapseContent!!
        }
        _CollapseContent = ImageVector.Builder(
            name = "CollapseContent",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 520f)
                lineTo(440f, 760f)
                lineTo(380f, 760f)
                lineTo(380f, 580f)
                lineTo(200f, 580f)
                lineTo(200f, 520f)
                lineTo(440f, 520f)
                close()
                moveTo(580f, 200f)
                lineTo(580f, 380f)
                lineTo(760f, 380f)
                lineTo(760f, 440f)
                lineTo(520f, 440f)
                lineTo(520f, 200f)
                lineTo(580f, 200f)
                close()
            }
        }.build()
        return _CollapseContent!!
    }

@Suppress("ObjectPropertyName")
private var _CollapseContent: ImageVector? = null
