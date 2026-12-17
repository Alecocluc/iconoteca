package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Speed12: ImageVector
    get() {
        if (_Speed12 != null) {
            return _Speed12!!
        }
        _Speed12 = ImageVector.Builder(
            name = "Speed12",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(287f, 683f)
                lineTo(287f, 337f)
                lineTo(204f, 337f)
                lineTo(204f, 277f)
                lineTo(347f, 277f)
                lineTo(347f, 683f)
                lineTo(287f, 683f)
                close()
                moveTo(407f, 683f)
                lineTo(407f, 623f)
                lineTo(467f, 623f)
                lineTo(467f, 683f)
                lineTo(407f, 683f)
                close()
                moveTo(527f, 683f)
                lineTo(757f, 683f)
                lineTo(757f, 623f)
                lineTo(587f, 623f)
                lineTo(587f, 508f)
                lineTo(697f, 508f)
                quadTo(721f, 508f, 739f, 490f)
                quadTo(757f, 472f, 757f, 448f)
                lineTo(757f, 337f)
                quadTo(757f, 313f, 739f, 295f)
                quadTo(721f, 277f, 697f, 277f)
                lineTo(527f, 277f)
                lineTo(527f, 337f)
                lineTo(697f, 337f)
                lineTo(697f, 448f)
                lineTo(587f, 448f)
                quadTo(563f, 448f, 545f, 466f)
                quadTo(527f, 484f, 527f, 508f)
                lineTo(527f, 683f)
                close()
            }
        }.build()
        return _Speed12!!
    }

@Suppress("ObjectPropertyName")
private var _Speed12: ImageVector? = null
