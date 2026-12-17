package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Paperclip: ImageVector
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
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(37.66f, 50.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineTo(87.09f, 143f)
                arcTo(24f, 24f, 0f, true, false, 121f, 177f)
                lineToRelative(49.32f, -50.32f)
                arcToRelative(8f, 8f, 0f, true, true, 11.42f, 11.2f)
                lineToRelative(-49.37f, 50.38f)
                arcToRelative(40f, 40f, 0f, true, true, -56.62f, -56.51f)
                lineTo(143f, 63.09f)
                arcTo(24f, 24f, 0f, true, true, 177f, 97f)
                lineTo(109.71f, 165.6f)
                arcToRelative(8f, 8f, 0f, true, true, -11.42f, -11.2f)
                lineTo(165.6f, 85.71f)
                arcToRelative(8f, 8f, 0f, false, false, 0.06f, -11.37f)
                close()
            }
        }.build()
        return _Paperclip!!
    }

@Suppress("ObjectPropertyName")
private var _Paperclip: ImageVector? = null
