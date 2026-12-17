package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ViewDay: ImageVector
    get() {
        if (_ViewDay != null) {
            return _ViewDay!!
        }
        _ViewDay = ImageVector.Builder(
            name = "ViewDay",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 800f)
                lineTo(120f, 740f)
                lineTo(840f, 740f)
                lineTo(840f, 800f)
                lineTo(120f, 800f)
                close()
                moveTo(120f, 629f)
                lineTo(120f, 331f)
                lineTo(840f, 331f)
                lineTo(840f, 629f)
                lineTo(120f, 629f)
                close()
                moveTo(120f, 220f)
                lineTo(120f, 160f)
                lineTo(840f, 160f)
                lineTo(840f, 220f)
                lineTo(120f, 220f)
                close()
            }
        }.build()
        return _ViewDay!!
    }

@Suppress("ObjectPropertyName")
private var _ViewDay: ImageVector? = null
