package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DataArray: ImageVector
    get() {
        if (_DataArray != null) {
            return _DataArray!!
        }
        _DataArray = ImageVector.Builder(
            name = "DataArray",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(600f, 800f)
                lineTo(600f, 740f)
                lineTo(740f, 740f)
                lineTo(740f, 220f)
                lineTo(600f, 220f)
                lineTo(600f, 160f)
                lineTo(800f, 160f)
                lineTo(800f, 800f)
                lineTo(600f, 800f)
                close()
                moveTo(160f, 800f)
                lineTo(160f, 160f)
                lineTo(360f, 160f)
                lineTo(360f, 220f)
                lineTo(220f, 220f)
                lineTo(220f, 740f)
                lineTo(360f, 740f)
                lineTo(360f, 800f)
                lineTo(160f, 800f)
                close()
            }
        }.build()
        return _DataArray!!
    }

@Suppress("ObjectPropertyName")
private var _DataArray: ImageVector? = null
