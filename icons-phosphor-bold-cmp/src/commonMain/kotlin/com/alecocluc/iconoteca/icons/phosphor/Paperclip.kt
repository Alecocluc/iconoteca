package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Paperclip: ImageVector
    get() {
        if (_Paperclip != null) {
            return _Paperclip!!
        }
        _Paperclip = ImageVector.Builder(
            name = "Paperclip",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212.48f, 136.49f)
                lineToRelative(-82.06f, 82f)
                arcToRelative(60f, 60f, 0f, false, true, -84.85f, -84.88f)
                lineToRelative(98.16f, -97.89f)
                arcToRelative(40f, 40f, 0f, false, true, 56.56f, 56.59f)
                lineToRelative(-0.17f, 0.16f)
                lineToRelative(-95.8f, 92.22f)
                arcToRelative(12f, 12f, 0f, true, true, -16.64f, -17.3f)
                lineToRelative(95.71f, -92.12f)
                arcToRelative(16f, 16f, 0f, false, false, -22.7f, -22.56f)
                lineTo(62.53f, 150.57f)
                arcToRelative(36f, 36f, 0f, false, false, 50.93f, 50.91f)
                lineToRelative(82.06f, -82f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                close()
            }
        }.build()
        return _Paperclip!!
    }

@Suppress("ObjectPropertyName")
private var _Paperclip: ImageVector? = null
