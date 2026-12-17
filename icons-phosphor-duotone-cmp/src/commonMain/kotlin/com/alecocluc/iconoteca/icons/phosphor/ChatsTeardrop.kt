package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ChatsTeardrop: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 152f)
                verticalLineToRelative(66f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(160f)
                arcToRelative(72f, 72f, 0f, false, true, -67.9f, -48f)
                horizontalLineTo(96f)
                arcToRelative(72f, 72f, 0f, false, false, 72f, -72f)
                horizontalLineToRelative(0f)
                arcToRelative(71.83f, 71.83f, 0f, false, false, -4.07f, -23.88f)
                horizontalLineToRelative(0f)
                arcTo(72f, 72f, 0f, false, true, 232f, 152f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(169.57f, 72.59f)
                arcTo(80f, 80f, 0f, false, false, 16f, 104f)
                verticalLineToRelative(66f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(86.67f)
                arcTo(80.15f, 80.15f, 0f, false, false, 160f, 232f)
                horizontalLineToRelative(66f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(152f)
                arcTo(80f, 80f, 0f, false, false, 169.57f, 72.59f)
                close()
                moveTo(32f, 104f)
                arcToRelative(64f, 64f, 0f, true, true, 64f, 64f)
                horizontalLineTo(32f)
                close()
                moveTo(224f, 216f)
                horizontalLineTo(160f)
                arcToRelative(64.14f, 64.14f, 0f, false, true, -55.68f, -32.43f)
                arcTo(79.93f, 79.93f, 0f, false, false, 174.7f, 89.71f)
                arcTo(64f, 64f, 0f, false, true, 224f, 152f)
                close()
            }
        }.build()
        return _ChatsTeardrop!!
    }

@Suppress("ObjectPropertyName")
private var _ChatsTeardrop: ImageVector? = null
