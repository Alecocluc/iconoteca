package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Paperclip: ImageVector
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
                moveTo(206.83f, 125.17f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                lineToRelative(-82.06f, 82f)
                arcToRelative(52f, 52f, 0f, false, true, -73.54f, -73.55f)
                lineTo(150.52f, 38.55f)
                arcToRelative(36f, 36f, 0f, true, true, 50.94f, 50.9f)
                lineToRelative(-99.3f, 100.69f)
                arcToRelative(20f, 20f, 0f, true, true, -28.3f, -28.27f)
                lineToRelative(83.29f, -84.68f)
                arcToRelative(4f, 4f, 0f, true, true, 5.7f, 5.61f)
                lineTo(79.54f, 167.5f)
                arcToRelative(12f, 12f, 0f, true, false, 16.95f, 17f)
                lineTo(195.78f, 83.81f)
                arcTo(28f, 28f, 0f, true, false, 156.2f, 44.18f)
                lineTo(56.91f, 144.87f)
                arcToRelative(44f, 44f, 0f, true, false, 62.21f, 62.26f)
                lineToRelative(82f, -82f)
                arcTo(4f, 4f, 0f, false, true, 206.83f, 125.17f)
                close()
            }
        }.build()
        return _Paperclip!!
    }

@Suppress("ObjectPropertyName")
private var _Paperclip: ImageVector? = null
