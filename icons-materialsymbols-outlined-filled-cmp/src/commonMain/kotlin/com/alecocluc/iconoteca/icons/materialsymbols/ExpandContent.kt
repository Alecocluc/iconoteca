package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ExpandContent: ImageVector
    get() {
        if (_ExpandContent != null) {
            return _ExpandContent!!
        }
        _ExpandContent = ImageVector.Builder(
            name = "ExpandContent",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 760f)
                lineTo(200f, 520f)
                lineTo(260f, 520f)
                lineTo(260f, 700f)
                lineTo(440f, 700f)
                lineTo(440f, 760f)
                lineTo(200f, 760f)
                close()
                moveTo(700f, 440f)
                lineTo(700f, 260f)
                lineTo(520f, 260f)
                lineTo(520f, 200f)
                lineTo(760f, 200f)
                lineTo(760f, 440f)
                lineTo(700f, 440f)
                close()
            }
        }.build()
        return _ExpandContent!!
    }

@Suppress("ObjectPropertyName")
private var _ExpandContent: ImageVector? = null
