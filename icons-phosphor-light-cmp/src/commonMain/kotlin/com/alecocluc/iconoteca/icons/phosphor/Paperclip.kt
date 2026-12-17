package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Paperclip: ImageVector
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
                moveTo(208.25f, 123.76f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.49f)
                lineToRelative(-82.06f, 82f)
                arcToRelative(54f, 54f, 0f, false, true, -76.36f, -76.39f)
                lineTo(149.1f, 37.14f)
                arcToRelative(38f, 38f, 0f, true, true, 53.77f, 53.72f)
                lineTo(103.59f, 191.54f)
                arcToRelative(22f, 22f, 0f, true, true, -31.15f, -31.09f)
                lineToRelative(83.28f, -84.67f)
                arcToRelative(6f, 6f, 0f, false, true, 8.56f, 8.42f)
                lineTo(81f, 168.91f)
                arcToRelative(10f, 10f, 0f, true, false, 14.11f, 14.18f)
                lineTo(194.35f, 82.4f)
                arcToRelative(26f, 26f, 0f, true, false, -36.74f, -36.8f)
                lineTo(58.33f, 146.28f)
                arcToRelative(42f, 42f, 0f, true, false, 59.37f, 59.44f)
                lineToRelative(82.06f, -82f)
                arcTo(6f, 6f, 0f, false, true, 208.25f, 123.76f)
                close()
            }
        }.build()
        return _Paperclip!!
    }

@Suppress("ObjectPropertyName")
private var _Paperclip: ImageVector? = null
