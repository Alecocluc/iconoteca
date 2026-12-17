package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ChatsTeardrop: ImageVector
    get() {
        if (_ChatsTeardrop != null) {
            return _ChatsTeardrop!!
        }
        _ChatsTeardrop = ImageVector.Builder(
            name = "ChatsTeardrop",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172.29f, 68.9f)
                arcTo(84f, 84f, 0f, false, false, 12f, 104f)
                verticalLineToRelative(66f)
                arcToRelative(18f, 18f, 0f, false, false, 18f, 18f)
                horizontalLineTo(84.1f)
                arcTo(84.18f, 84.18f, 0f, false, false, 160f, 236f)
                horizontalLineToRelative(66f)
                arcToRelative(18f, 18f, 0f, false, false, 18f, -18f)
                verticalLineTo(152f)
                arcTo(84f, 84f, 0f, false, false, 172.29f, 68.9f)
                close()
                moveTo(36f, 104f)
                arcToRelative(60f, 60f, 0f, true, true, 60f, 60f)
                horizontalLineTo(36f)
                close()
                moveTo(220f, 212f)
                horizontalLineTo(160f)
                arcToRelative(60.14f, 60.14f, 0f, false, true, -49f, -25.37f)
                arcToRelative(83.93f, 83.93f, 0f, false, false, 68.55f, -91.37f)
                arcTo(60f, 60f, 0f, false, true, 220f, 152f)
                close()
            }
        }.build()
        return _ChatsTeardrop!!
    }

@Suppress("ObjectPropertyName")
private var _ChatsTeardrop: ImageVector? = null
