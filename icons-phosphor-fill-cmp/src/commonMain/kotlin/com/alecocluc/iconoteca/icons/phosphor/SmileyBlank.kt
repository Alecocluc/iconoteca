package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.SmileyBlank: ImageVector
    get() {
        if (_SmileyBlank != null) {
            return _SmileyBlank!!
        }
        _SmileyBlank = ImageVector.Builder(
            name = "SmileyBlank",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.13f, 104.13f, 0f, false, false, 128f, 24f)
                close()
                moveTo(92f, 120f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 92f, 120f)
                close()
                moveToRelative(72f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 164f, 120f)
                close()
            }
        }.build()
        return _SmileyBlank!!
    }

@Suppress("ObjectPropertyName")
private var _SmileyBlank: ImageVector? = null
