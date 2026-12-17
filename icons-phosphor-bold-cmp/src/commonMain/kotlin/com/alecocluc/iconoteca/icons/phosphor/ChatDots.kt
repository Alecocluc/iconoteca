package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ChatDots: ImageVector
    get() {
        if (_ChatDots != null) {
            return _ChatDots!!
        }
        _ChatDots = ImageVector.Builder(
            name = "ChatDots",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 44f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 64f)
                verticalLineTo(224f)
                arcTo(19.82f, 19.82f, 0f, false, false, 31.56f, 242.1f)
                arcToRelative(20.14f, 20.14f, 0f, false, false, 8.49f, 1.9f)
                arcToRelative(19.91f, 19.91f, 0f, false, false, 12.82f, -4.72f)
                lineToRelative(0.19f, -0.16f)
                lineTo(84f, 212f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, false, 216f, 44f)
                close()
                moveToRelative(-4f, 144f)
                horizontalLineTo(82.5f)
                arcToRelative(20f, 20f, 0f, false, false, -12.87f, 4.69f)
                lineToRelative(-0.19f, 0.16f)
                lineTo(44f, 215.14f)
                verticalLineTo(68f)
                horizontalLineTo(212f)
                close()
                moveTo(88f, 128f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 88f, 128f)
                close()
                moveToRelative(48f, 0f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 136f, 128f)
                close()
            }
        }.build()
        return _ChatDots!!
    }

@Suppress("ObjectPropertyName")
private var _ChatDots: ImageVector? = null
