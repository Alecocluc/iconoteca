package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatLock28: ImageVector
    get() {
        if (_ChatLock28 != null) {
            return _ChatLock28!!
        }
        _ChatLock28 = ImageVector.Builder(
            name = "ChatLock28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 24.5f)
                curveToRelative(-1.78f, 0f, -3.46f, -0.44f, -4.93f, -1.23f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.12f, -0.12f)
                lineTo(3.61f, 24.4f)
                lineToRelative(1.24f, -4.34f)
                curveToRelative(0.1f, -0.37f, 0.06f, -0.77f, -0.12f, -1.12f)
                arcToRelative(10.5f, 10.5f, 0f, true, true, 19.77f, -4.59f)
                curveToRelative(0.62f, 0.71f, 1f, 1.64f, 1f, 2.66f)
                verticalLineToRelative(0.04f)
                lineToRelative(0.1f, 0.02f)
                arcTo(12.02f, 12.02f, 0f, false, false, 14f, 2f)
                arcTo(12f, 12f, 0f, false, false, 3.4f, 19.64f)
                lineToRelative(-1.35f, 4.77f)
                curveToRelative(-0.27f, 0.94f, 0.6f, 1.81f, 1.54f, 1.54f)
                lineToRelative(4.77f, -1.35f)
                arcToRelative(11.95f, 11.95f, 0f, false, false, 6.8f, 1.35f)
                arcTo(3f, 3f, 0f, false, true, 15f, 25f)
                verticalLineToRelative(-0.55f)
                curveToRelative(-0.33f, 0.03f, -0.66f, 0.05f, -1f, 0.05f)
                close()
                moveToRelative(4.5f, -6.5f)
                horizontalLineTo(18f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-0.5f)
                verticalLineToRelative(-1f)
                arcToRelative(3f, 3f, 0f, true, false, -6f, 0f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(1.5f, -1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(3f, 5.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
            }
        }.build()
        return _ChatLock28!!
    }

@Suppress("ObjectPropertyName")
private var _ChatLock28: ImageVector? = null
