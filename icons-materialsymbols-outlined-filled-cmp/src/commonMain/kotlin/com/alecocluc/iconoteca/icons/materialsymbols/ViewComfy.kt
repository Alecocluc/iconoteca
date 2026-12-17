package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ViewComfy: ImageVector
    get() {
        if (_ViewComfy != null) {
            return _ViewComfy!!
        }
        _ViewComfy = ImageVector.Builder(
            name = "ViewComfy",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 450f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 450f)
                lineTo(80f, 450f)
                close()
                moveTo(383f, 800f)
                lineTo(383f, 510f)
                lineTo(880f, 510f)
                lineTo(880f, 800f)
                lineTo(383f, 800f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 510f)
                lineTo(323f, 510f)
                lineTo(323f, 800f)
                lineTo(80f, 800f)
                close()
            }
        }.build()
        return _ViewComfy!!
    }

@Suppress("ObjectPropertyName")
private var _ViewComfy: ImageVector? = null
