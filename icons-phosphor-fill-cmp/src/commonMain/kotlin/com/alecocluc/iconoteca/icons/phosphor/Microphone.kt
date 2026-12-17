package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Microphone: ImageVector
    get() {
        if (_Microphone != null) {
            return _Microphone!!
        }
        _Microphone = ImageVector.Builder(
            name = "Microphone",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 128f)
                verticalLineTo(64f)
                arcToRelative(48f, 48f, 0f, false, true, 96f, 0f)
                verticalLineToRelative(64f)
                arcToRelative(48f, 48f, 0f, false, true, -96f, 0f)
                close()
                moveToRelative(128f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                arcToRelative(64f, 64f, 0f, false, true, -128f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                arcToRelative(80.11f, 80.11f, 0f, false, false, 72f, 79.6f)
                verticalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(207.6f)
                arcTo(80.11f, 80.11f, 0f, false, false, 208f, 128f)
                close()
            }
        }.build()
        return _Microphone!!
    }

@Suppress("ObjectPropertyName")
private var _Microphone: ImageVector? = null
