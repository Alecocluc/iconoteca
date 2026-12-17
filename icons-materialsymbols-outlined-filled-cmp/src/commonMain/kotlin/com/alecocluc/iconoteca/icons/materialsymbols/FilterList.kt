package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FilterList: ImageVector
    get() {
        if (_FilterList != null) {
            return _FilterList!!
        }
        _FilterList = ImageVector.Builder(
            name = "FilterList",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(400f, 720f)
                lineTo(400f, 660f)
                lineTo(560f, 660f)
                lineTo(560f, 720f)
                lineTo(400f, 720f)
                close()
                moveTo(240f, 510f)
                lineTo(240f, 450f)
                lineTo(720f, 450f)
                lineTo(720f, 510f)
                lineTo(240f, 510f)
                close()
                moveTo(120f, 300f)
                lineTo(120f, 240f)
                lineTo(840f, 240f)
                lineTo(840f, 300f)
                lineTo(120f, 300f)
                close()
            }
        }.build()
        return _FilterList!!
    }

@Suppress("ObjectPropertyName")
private var _FilterList: ImageVector? = null
