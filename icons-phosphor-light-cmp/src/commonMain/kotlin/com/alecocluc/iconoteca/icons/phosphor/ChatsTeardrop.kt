package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ChatsTeardrop: ImageVector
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
                moveTo(168.16f, 74.42f)
                arcTo(78f, 78f, 0f, false, false, 18f, 104f)
                verticalLineToRelative(66f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(88f)
                arcToRelative(78.15f, 78.15f, 0f, false, false, 72f, 48f)
                horizontalLineToRelative(66f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(152f)
                arcTo(78f, 78f, 0f, false, false, 168.16f, 74.42f)
                close()
                moveTo(30f, 104f)
                arcToRelative(66f, 66f, 0f, true, true, 66f, 66f)
                horizontalLineTo(30f)
                close()
                moveTo(226f, 218f)
                horizontalLineTo(160f)
                arcToRelative(66.13f, 66.13f, 0f, false, true, -58.89f, -36.19f)
                arcToRelative(77.92f, 77.92f, 0f, false, false, 71f, -94.68f)
                arcTo(66f, 66f, 0f, false, true, 226f, 152f)
                close()
            }
        }.build()
        return _ChatsTeardrop!!
    }

@Suppress("ObjectPropertyName")
private var _ChatsTeardrop: ImageVector? = null
