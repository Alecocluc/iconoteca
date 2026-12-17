package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.DataTable: ImageVector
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
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 340f)
                lineTo(780f, 340f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 340f)
                close()
                moveTo(180f, 560f)
                lineTo(780f, 560f)
                lineTo(780f, 400f)
                lineTo(180f, 400f)
                lineTo(180f, 560f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 620f)
                lineTo(180f, 620f)
                lineTo(180f, 780f)
                close()
                moveTo(243f, 290f)
                lineTo(243f, 230f)
                lineTo(303f, 230f)
                lineTo(303f, 290f)
                lineTo(243f, 290f)
                close()
                moveTo(243f, 510f)
                lineTo(243f, 450f)
                lineTo(303f, 450f)
                lineTo(303f, 510f)
                lineTo(243f, 510f)
                close()
                moveTo(243f, 730f)
                lineTo(243f, 670f)
                lineTo(303f, 670f)
                lineTo(303f, 730f)
                lineTo(243f, 730f)
                close()
            }
        }.build()
        return _DataTable!!
    }

@Suppress("ObjectPropertyName")
private var _DataTable: ImageVector? = null
