package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Title: ImageVector
    get() {
        if (_Title != null) {
            return _Title!!
        }
        _Title = ImageVector.Builder(
            name = "Title",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(430f, 800f)
                lineTo(430f, 260f)
                lineTo(200f, 260f)
                lineTo(200f, 160f)
                lineTo(760f, 160f)
                lineTo(760f, 260f)
                lineTo(530f, 260f)
                lineTo(530f, 800f)
                lineTo(430f, 800f)
                close()
            }
        }.build()
        return _Title!!
    }

@Suppress("ObjectPropertyName")
private var _Title: ImageVector? = null
