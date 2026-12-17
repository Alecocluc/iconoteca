package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Speed15: ImageVector
    get() {
        if (_Speed15 != null) {
            return _Speed15!!
        }
        _Speed15 = ImageVector.Builder(
            name = "Speed15",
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
                lineTo(527f, 623f)
                lineTo(697f, 623f)
                lineTo(697f, 508f)
                lineTo(527f, 508f)
                lineTo(527f, 277f)
                lineTo(757f, 277f)
                lineTo(757f, 337f)
                lineTo(587f, 337f)
                lineTo(587f, 448f)
                lineTo(697f, 448f)
                quadTo(721f, 448f, 739f, 466f)
                quadTo(757f, 484f, 757f, 508f)
                lineTo(757f, 623f)
                quadTo(757f, 647f, 739f, 665f)
                quadTo(721f, 683f, 697f, 683f)
                lineTo(527f, 683f)
                close()
            }
        }.build()
        return _Speed15!!
    }

@Suppress("ObjectPropertyName")
private var _Speed15: ImageVector? = null
