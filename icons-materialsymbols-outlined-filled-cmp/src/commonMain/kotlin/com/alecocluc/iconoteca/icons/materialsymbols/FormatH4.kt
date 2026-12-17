package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatH4: ImageVector
    get() {
        if (_FormatH4 != null) {
            return _FormatH4!!
        }
        _FormatH4 = ImageVector.Builder(
            name = "FormatH4",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 680f)
                lineTo(120f, 280f)
                lineTo(180f, 280f)
                lineTo(180f, 450f)
                lineTo(360f, 450f)
                lineTo(360f, 280f)
                lineTo(420f, 280f)
                lineTo(420f, 680f)
                lineTo(360f, 680f)
                lineTo(360f, 510f)
                lineTo(180f, 510f)
                lineTo(180f, 680f)
                lineTo(120f, 680f)
                close()
                moveTo(740f, 680f)
                lineTo(740f, 550f)
                lineTo(540f, 550f)
                lineTo(540f, 280f)
                lineTo(600f, 280f)
                lineTo(600f, 490f)
                lineTo(740f, 490f)
                lineTo(740f, 280f)
                lineTo(800f, 280f)
                lineTo(800f, 490f)
                lineTo(880f, 490f)
                lineTo(880f, 550f)
                lineTo(800f, 550f)
                lineTo(800f, 680f)
                lineTo(740f, 680f)
                close()
            }
        }.build()
        return _FormatH4!!
    }

@Suppress("ObjectPropertyName")
private var _FormatH4: ImageVector? = null
