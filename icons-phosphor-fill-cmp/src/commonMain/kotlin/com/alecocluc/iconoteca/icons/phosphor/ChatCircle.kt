package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ChatCircle: ImageVector
    get() {
        if (_ChatCircle != null) {
            return _ChatCircle!!
        }
        _ChatCircle = ImageVector.Builder(
            name = "ChatCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 128f)
                arcTo(104f, 104f, 0f, false, true, 79.12f, 219.82f)
                lineTo(45.07f, 231.17f)
                arcToRelative(16f, 16f, 0f, false, true, -20.24f, -20.24f)
                lineToRelative(11.35f, -34.05f)
                arcTo(104f, 104f, 0f, true, true, 232f, 128f)
                close()
            }
        }.build()
        return _ChatCircle!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCircle: ImageVector? = null
