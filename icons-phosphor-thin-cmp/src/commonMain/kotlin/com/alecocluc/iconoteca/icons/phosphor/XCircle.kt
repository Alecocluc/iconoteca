package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.XCircle: ImageVector
    get() {
        if (_XCircle != null) {
            return _XCircle!!
        }
        _XCircle = ImageVector.Builder(
            name = "XCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(162.83f, 98.83f)
                lineTo(133.66f, 128f)
                lineToRelative(29.17f, 29.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineTo(128f, 133.66f)
                lineTo(98.83f, 162.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineTo(122.34f, 128f)
                lineTo(93.17f, 98.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(128f, 122.34f)
                lineToRelative(29.17f, -29.17f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, 5.66f)
                close()
                moveTo(228f, 128f)
                arcTo(100f, 100f, 0f, true, true, 128f, 28f)
                arcTo(100.11f, 100.11f, 0f, false, true, 228f, 128f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(92f, 92f, 0f, true, false, -92f, 92f)
                arcTo(92.1f, 92.1f, 0f, false, false, 220f, 128f)
                close()
            }
        }.build()
        return _XCircle!!
    }

@Suppress("ObjectPropertyName")
private var _XCircle: ImageVector? = null
