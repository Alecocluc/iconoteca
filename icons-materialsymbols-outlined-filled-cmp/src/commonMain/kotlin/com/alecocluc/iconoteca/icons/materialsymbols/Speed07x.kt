package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Speed07x: ImageVector
    get() {
        if (_Speed07x != null) {
            return _Speed07x!!
        }
        _Speed07x = ImageVector.Builder(
            name = "Speed07x",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(539f, 680f)
                lineTo(653f, 474f)
                lineTo(544f, 280f)
                lineTo(609f, 280f)
                lineTo(689f, 423f)
                lineTo(768f, 280f)
                lineTo(833f, 280f)
                lineTo(725f, 474f)
                lineTo(840f, 680f)
                lineTo(776f, 680f)
                lineTo(689f, 526f)
                lineTo(604f, 680f)
                lineTo(539f, 680f)
                close()
                moveTo(160f, 683f)
                lineTo(160f, 623f)
                lineTo(220f, 623f)
                lineTo(220f, 683f)
                lineTo(160f, 683f)
                close()
                moveTo(303f, 682f)
                lineTo(395f, 337f)
                lineTo(225f, 337f)
                lineTo(225f, 277f)
                lineTo(395f, 277f)
                quadTo(419f, 277f, 437f, 293f)
                quadTo(455f, 309f, 455f, 333f)
                quadTo(455f, 336f, 453f, 346f)
                lineTo(363f, 682f)
                lineTo(303f, 682f)
                close()
            }
        }.build()
        return _Speed07x!!
    }

@Suppress("ObjectPropertyName")
private var _Speed07x: ImageVector? = null
