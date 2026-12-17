package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DataTable: ImageVector
    get() {
        if (_DataTable != null) {
            return _DataTable!!
        }
        _DataTable = ImageVector.Builder(
            name = "DataTable",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 332f)
                lineTo(840f, 332f)
                lineTo(840f, 160f)
                lineTo(120f, 160f)
                lineTo(120f, 332f)
                close()
                moveTo(120f, 566f)
                lineTo(840f, 566f)
                lineTo(840f, 394f)
                lineTo(120f, 394f)
                lineTo(120f, 566f)
                close()
                moveTo(120f, 800f)
                lineTo(840f, 800f)
                lineTo(840f, 628f)
                lineTo(120f, 628f)
                lineTo(120f, 800f)
                close()
                moveTo(183f, 276f)
                lineTo(183f, 216f)
                lineTo(243f, 216f)
                lineTo(243f, 276f)
                lineTo(183f, 276f)
                close()
                moveTo(183f, 510f)
                lineTo(183f, 450f)
                lineTo(243f, 450f)
                lineTo(243f, 510f)
                lineTo(183f, 510f)
                close()
                moveTo(183f, 744f)
                lineTo(183f, 684f)
                lineTo(243f, 684f)
                lineTo(243f, 744f)
                lineTo(183f, 744f)
                close()
            }
        }.build()
        return _DataTable!!
    }

@Suppress("ObjectPropertyName")
private var _DataTable: ImageVector? = null
