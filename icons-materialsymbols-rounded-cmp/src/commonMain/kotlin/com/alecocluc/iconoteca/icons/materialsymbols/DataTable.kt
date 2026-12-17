package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.DataTable: ImageVector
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
                moveTo(251.5f, 281.32f)
                quadTo(243f, 272.65f, 243f, 259.82f)
                quadTo(243f, 247f, 251.68f, 238.5f)
                quadTo(260.35f, 230f, 273.18f, 230f)
                quadTo(286f, 230f, 294.5f, 238.68f)
                quadTo(303f, 247.35f, 303f, 260.18f)
                quadTo(303f, 273f, 294.32f, 281.5f)
                quadTo(285.65f, 290f, 272.82f, 290f)
                quadTo(260f, 290f, 251.5f, 281.32f)
                close()
                moveTo(251.5f, 501.32f)
                quadTo(243f, 492.65f, 243f, 479.82f)
                quadTo(243f, 467f, 251.68f, 458.5f)
                quadTo(260.35f, 450f, 273.18f, 450f)
                quadTo(286f, 450f, 294.5f, 458.68f)
                quadTo(303f, 467.35f, 303f, 480.18f)
                quadTo(303f, 493f, 294.32f, 501.5f)
                quadTo(285.65f, 510f, 272.82f, 510f)
                quadTo(260f, 510f, 251.5f, 501.32f)
                close()
                moveTo(251.5f, 721.32f)
                quadTo(243f, 712.65f, 243f, 699.82f)
                quadTo(243f, 687f, 251.68f, 678.5f)
                quadTo(260.35f, 670f, 273.18f, 670f)
                quadTo(286f, 670f, 294.5f, 678.68f)
                quadTo(303f, 687.35f, 303f, 700.18f)
                quadTo(303f, 713f, 294.32f, 721.5f)
                quadTo(285.65f, 730f, 272.82f, 730f)
                quadTo(260f, 730f, 251.5f, 721.32f)
                close()
            }
        }.build()
        return _DataTable!!
    }

@Suppress("ObjectPropertyName")
private var _DataTable: ImageVector? = null
