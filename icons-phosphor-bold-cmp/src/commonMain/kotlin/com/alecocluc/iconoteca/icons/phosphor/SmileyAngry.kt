package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SmileyAngry: ImageVector
    get() {
        if (_SmileyAngry != null) {
            return _SmileyAngry!!
        }
        _SmileyAngry = ImageVector.Builder(
            name = "SmileyAngry",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(92f, 156f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 92f, 156f)
                close()
                moveToRelative(72f, -32f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 164f, 124f)
                close()
                moveToRelative(72f, 4f)
                arcTo(108f, 108f, 0f, true, true, 128f, 20f)
                arcTo(108.12f, 108.12f, 0f, false, true, 236f, 128f)
                close()
                moveToRelative(-24f, 0f)
                arcToRelative(84f, 84f, 0f, true, false, -84f, 84f)
                arcTo(84.09f, 84.09f, 0f, false, false, 212f, 128f)
                close()
                moveTo(85.34f, 102f)
                lineToRelative(36f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 13.32f, 0f)
                lineToRelative(36f, -24f)
                arcToRelative(12f, 12f, 0f, false, false, -13.32f, -20f)
                lineTo(128f, 101.58f)
                lineTo(98.66f, 82f)
                arcToRelative(12f, 12f, 0f, false, false, -13.32f, 20f)
                close()
                moveTo(154f, 167.12f)
                arcToRelative(51.1f, 51.1f, 0f, false, false, -52f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 20.76f)
                arcToRelative(27.13f, 27.13f, 0f, false, true, 28f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, -20.76f)
                close()
            }
        }.build()
        return _SmileyAngry!!
    }

@Suppress("ObjectPropertyName")
private var _SmileyAngry: ImageVector? = null
