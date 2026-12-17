package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Paperclip: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(180.75f, 104.75f)
                lineTo(204f, 128f)
                lineToRelative(-82.06f, 81.94f)
                arcToRelative(48f, 48f, 0f, false, true, -67.88f, -67.88f)
                lineTo(153.37f, 41.37f)
                arcToRelative(32f, 32f, 0f, false, true, 45.26f, 45.26f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(209.66f, 122.34f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.32f)
                lineToRelative(-82.05f, 82f)
                arcToRelative(56f, 56f, 0f, false, true, -79.2f, -79.21f)
                lineTo(147.67f, 35.73f)
                arcToRelative(40f, 40f, 0f, true, true, 56.61f, 56.55f)
                lineTo(105f, 193f)
                arcTo(24f, 24f, 0f, true, true, 71f, 159f)
                lineTo(154.3f, 74.38f)
                arcTo(8f, 8f, 0f, true, true, 165.7f, 85.6f)
                lineTo(82.39f, 170.31f)
                arcToRelative(8f, 8f, 0f, true, false, 11.27f, 11.36f)
                lineTo(192.93f, 81f)
                arcTo(24f, 24f, 0f, true, false, 159f, 47f)
                lineTo(59.76f, 147.68f)
                arcToRelative(40f, 40f, 0f, true, false, 56.53f, 56.62f)
                lineToRelative(82.06f, -82f)
                arcTo(8f, 8f, 0f, false, true, 209.66f, 122.34f)
                close()
            }
        }.build()
        return _Paperclip!!
    }

@Suppress("ObjectPropertyName")
private var _Paperclip: ImageVector? = null
