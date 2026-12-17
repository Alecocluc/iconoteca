package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.TableRowsNarrow: ImageVector
    get() {
        if (_TableRowsNarrow != null) {
            return _TableRowsNarrow!!
        }
        _TableRowsNarrow = ImageVector.Builder(
            name = "TableRowsNarrow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 645f)
                lineTo(840f, 645f)
                lineTo(840f, 510f)
                lineTo(120f, 510f)
                lineTo(120f, 645f)
                close()
                moveTo(120f, 450f)
                lineTo(840f, 450f)
                lineTo(840f, 315f)
                lineTo(120f, 315f)
                lineTo(120f, 450f)
                close()
                moveTo(120f, 255f)
                lineTo(840f, 255f)
                lineTo(840f, 120f)
                lineTo(120f, 120f)
                lineTo(120f, 255f)
                close()
                moveTo(840f, 840f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                close()
                moveTo(120f, 840f)
                lineTo(840f, 840f)
                lineTo(840f, 705f)
                lineTo(120f, 705f)
                lineTo(120f, 840f)
                close()
            }
        }.build()
        return _TableRowsNarrow!!
    }

@Suppress("ObjectPropertyName")
private var _TableRowsNarrow: ImageVector? = null
