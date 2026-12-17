package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SmileyXEyes: ImageVector
    get() {
        if (_SmileyXEyes != null) {
            return _SmileyXEyes!!
        }
        _SmileyXEyes = ImageVector.Builder(
            name = "SmileyXEyes",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(92f, 92f, 0f, true, true, 92f, -92f)
                arcTo(92.1f, 92.1f, 0f, false, true, 128f, 220f)
                close()
                moveTo(186.83f, 98.83f)
                lineTo(173.66f, 112f)
                lineToRelative(13.17f, 13.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineTo(168f, 117.66f)
                lineToRelative(-13.17f, 13.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineTo(162.34f, 112f)
                lineTo(149.17f, 98.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(168f, 106.34f)
                lineToRelative(13.17f, -13.17f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, 5.66f)
                close()
                moveToRelative(-80f, 0f)
                lineTo(93.66f, 112f)
                lineToRelative(13.17f, 13.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineTo(88f, 117.66f)
                lineTo(74.83f, 130.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineTo(82.34f, 112f)
                lineTo(69.17f, 98.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(88f, 106.34f)
                lineToRelative(13.17f, -13.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 5.66f)
                close()
                moveTo(136f, 180f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 136f, 180f)
                close()
            }
        }.build()
        return _SmileyXEyes!!
    }

@Suppress("ObjectPropertyName")
private var _SmileyXEyes: ImageVector? = null
