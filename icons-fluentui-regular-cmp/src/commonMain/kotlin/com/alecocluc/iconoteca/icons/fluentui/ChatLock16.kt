package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatLock16: ImageVector
    get() {
        if (_ChatLock16 != null) {
            return _ChatLock16!!
        }
        _ChatLock16 = ImageVector.Builder(
            name = "ChatLock16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, false, true, 7f, 7f)
                verticalLineToRelative(0.26f)
                arcToRelative(1.99f, 1.99f, 0f, false, false, -0.5f, -0.2f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.83f, -0.34f, -1.59f, -0.9f, -2.13f)
                arcTo(6f, 6f, 0f, true, false, 2.94f, 11.2f)
                curveToRelative(0.08f, 0.12f, 0.1f, 0.28f, 0.05f, 0.42f)
                lineToRelative(-0.69f, 2.08f)
                lineToRelative(2.08f, -0.7f)
                curveToRelative(0.15f, -0.03f, 0.29f, -0.03f, 0.42f, 0.06f)
                curveToRelative(0.66f, 0.42f, 1.4f, 0.71f, 2.21f, 0.84f)
                verticalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, false, 0.24f, 0.96f)
                curveToRelative(-1f, -0.11f, -1.95f, -0.43f, -2.78f, -0.92f)
                lineToRelative(-2.8f, 0.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, -0.63f)
                lineToRelative(0.93f, -2.8f)
                arcTo(7f, 7f, 0f, false, true, 8f, 1f)
                close()
                moveToRelative(3.5f, 5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(0.5f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(0f, 5.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(0f, -4.25f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
            }
        }.build()
        return _ChatLock16!!
    }

@Suppress("ObjectPropertyName")
private var _ChatLock16: ImageVector? = null
