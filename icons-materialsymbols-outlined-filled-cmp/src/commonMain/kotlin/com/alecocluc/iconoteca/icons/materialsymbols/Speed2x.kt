package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Speed2x: ImageVector
    get() {
        if (_Speed2x != null) {
            return _Speed2x!!
        }
        _Speed2x = ImageVector.Builder(
            name = "Speed2x",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(205f, 683f)
                lineTo(205f, 508f)
                quadTo(205f, 484f, 223f, 466f)
                quadTo(241f, 448f, 265f, 448f)
                lineTo(375f, 448f)
                lineTo(375f, 337f)
                lineTo(205f, 337f)
                lineTo(205f, 277f)
                lineTo(375f, 277f)
                quadTo(399f, 277f, 417f, 295f)
                quadTo(435f, 313f, 435f, 337f)
                lineTo(435f, 448f)
                quadTo(435f, 472f, 417f, 490f)
                quadTo(399f, 508f, 375f, 508f)
                lineTo(265f, 508f)
                lineTo(265f, 623f)
                lineTo(435f, 623f)
                lineTo(435f, 683f)
                lineTo(205f, 683f)
                close()
                moveTo(490f, 680f)
                lineTo(604f, 474f)
                lineTo(495f, 280f)
                lineTo(560f, 280f)
                lineTo(640f, 423f)
                lineTo(719f, 280f)
                lineTo(784f, 280f)
                lineTo(676f, 474f)
                lineTo(791f, 680f)
                lineTo(727f, 680f)
                lineTo(640f, 526f)
                lineTo(555f, 680f)
                lineTo(490f, 680f)
                close()
            }
        }.build()
        return _Speed2x!!
    }

@Suppress("ObjectPropertyName")
private var _Speed2x: ImageVector? = null
