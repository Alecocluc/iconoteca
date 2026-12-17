package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ClearAll: ImageVector
    get() {
        if (_ClearAll != null) {
            return _ClearAll!!
        }
        _ClearAll = ImageVector.Builder(
            name = "ClearAll",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 680f)
                lineTo(120f, 620f)
                lineTo(680f, 620f)
                lineTo(680f, 680f)
                lineTo(120f, 680f)
                close()
                moveTo(200f, 510f)
                lineTo(200f, 450f)
                lineTo(760f, 450f)
                lineTo(760f, 510f)
                lineTo(200f, 510f)
                close()
                moveTo(280f, 340f)
                lineTo(280f, 280f)
                lineTo(840f, 280f)
                lineTo(840f, 340f)
                lineTo(280f, 340f)
                close()
            }
        }.build()
        return _ClearAll!!
    }

@Suppress("ObjectPropertyName")
private var _ClearAll: ImageVector? = null
