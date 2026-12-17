package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SmileyNervous: ImageVector
    get() {
        if (_SmileyNervous != null) {
            return _SmileyNervous!!
        }
        _SmileyNervous = ImageVector.Builder(
            name = "SmileyNervous",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(178.83f, 165.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineTo(160f, 157.66f)
                lineToRelative(-13.17f, 13.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineTo(128f, 157.66f)
                lineToRelative(-13.17f, 13.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineTo(96f, 157.66f)
                lineTo(82.83f, 170.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineToRelative(16f, -16f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                lineTo(112f, 162.34f)
                lineToRelative(13.17f, -13.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                lineTo(144f, 162.34f)
                lineToRelative(13.17f, -13.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                close()
                moveTo(228f, 128f)
                arcTo(100f, 100f, 0f, true, true, 128f, 28f)
                arcTo(100.11f, 100.11f, 0f, false, true, 228f, 128f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(92f, 92f, 0f, true, false, -92f, 92f)
                arcTo(92.1f, 92.1f, 0f, false, false, 220f, 128f)
                close()
                moveTo(92f, 116f)
                arcToRelative(8f, 8f, 0f, true, false, -8f, -8f)
                arcTo(8f, 8f, 0f, false, false, 92f, 116f)
                close()
                moveToRelative(72f, 0f)
                arcToRelative(8f, 8f, 0f, true, false, -8f, -8f)
                arcTo(8f, 8f, 0f, false, false, 164f, 116f)
                close()
            }
        }.build()
        return _SmileyNervous!!
    }

@Suppress("ObjectPropertyName")
private var _SmileyNervous: ImageVector? = null
