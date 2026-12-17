package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.GoToLine: ImageVector
    get() {
        if (_GoToLine != null) {
            return _GoToLine!!
        }
        _GoToLine = ImageVector.Builder(
            name = "GoToLine",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(430f, 260f)
                lineTo(430f, 160f)
                lineTo(530f, 160f)
                lineTo(530f, 260f)
                lineTo(430f, 260f)
                close()
                moveTo(430f, 800f)
                lineTo(430f, 700f)
                lineTo(530f, 700f)
                lineTo(530f, 800f)
                lineTo(430f, 800f)
                close()
            }
        }.build()
        return _GoToLine!!
    }

@Suppress("ObjectPropertyName")
private var _GoToLine: ImageVector? = null
