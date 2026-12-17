package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatClear: ImageVector
    get() {
        if (_FormatClear != null) {
            return _FormatClear!!
        }
        _FormatClear = ImageVector.Builder(
            name = "FormatClear",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(507f, 436f)
                lineTo(430f, 360f)
                lineTo(454f, 304f)
                lineTo(375f, 304f)
                lineTo(271f, 200f)
                lineTo(800f, 200f)
                lineTo(800f, 300f)
                lineTo(565f, 300f)
                lineTo(507f, 436f)
                close()
                moveTo(806f, 904f)
                lineTo(457f, 554f)
                lineTo(369f, 760f)
                lineTo(260f, 760f)
                lineTo(380f, 478f)
                lineTo(56f, 154f)
                lineTo(98f, 112f)
                lineTo(848f, 862f)
                lineTo(806f, 904f)
                close()
            }
        }.build()
        return _FormatClear!!
    }

@Suppress("ObjectPropertyName")
private var _FormatClear: ImageVector? = null
