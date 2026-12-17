package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ChatDots: ImageVector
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
                moveTo(216f, 52f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 64f)
                verticalLineTo(224f)
                arcToRelative(11.89f, 11.89f, 0f, false, false, 6.93f, 10.88f)
                arcTo(12.17f, 12.17f, 0f, false, false, 40f, 236f)
                arcToRelative(11.89f, 11.89f, 0f, false, false, 7.69f, -2.83f)
                lineToRelative(0.06f, -0.06f)
                lineToRelative(32.14f, -28.17f)
                arcTo(4f, 4f, 0f, false, true, 82.5f, 204f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 216f, 52f)
                close()
                moveToRelative(4f, 140f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(82.5f)
                arcToRelative(12.1f, 12.1f, 0f, false, false, -7.79f, 2.87f)
                lineToRelative(-32.16f, 28.2f)
                arcTo(4f, 4f, 0f, false, true, 36f, 224f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(-84f, -64f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 136f, 128f)
                close()
                moveToRelative(-44f, 0f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 92f, 128f)
                close()
                moveToRelative(88f, 0f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 180f, 128f)
                close()
            }
        }.build()
        return _ChatDots!!
    }

@Suppress("ObjectPropertyName")
private var _ChatDots: ImageVector? = null
