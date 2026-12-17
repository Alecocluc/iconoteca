package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Functions: ImageVector
    get() {
        if (_Functions != null) {
            return _Functions!!
        }
        _Functions = ImageVector.Builder(
            name = "Functions",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 800f)
                lineTo(240f, 737f)
                lineTo(515f, 480f)
                lineTo(240f, 223f)
                lineTo(240f, 160f)
                lineTo(720f, 160f)
                lineTo(720f, 260f)
                lineTo(396f, 260f)
                lineTo(631f, 480f)
                lineTo(396f, 700f)
                lineTo(720f, 700f)
                lineTo(720f, 800f)
                lineTo(240f, 800f)
                close()
            }
        }.build()
        return _Functions!!
    }

@Suppress("ObjectPropertyName")
private var _Functions: ImageVector? = null
