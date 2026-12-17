package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatLock28: ImageVector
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
                moveTo(14f, 2f)
                arcTo(12f, 12f, 0f, false, false, 3.4f, 19.64f)
                lineToRelative(-1.35f, 4.77f)
                curveToRelative(-0.27f, 0.94f, 0.6f, 1.81f, 1.54f, 1.54f)
                lineToRelative(4.77f, -1.35f)
                arcToRelative(11.95f, 11.95f, 0f, false, false, 6.8f, 1.35f)
                arcTo(3f, 3f, 0f, false, true, 15f, 25f)
                verticalLineToRelative(-5f)
                arcToRelative(3f, 3f, 0f, false, true, 2.5f, -2.96f)
                verticalLineTo(17f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(0.04f)
                lineToRelative(0.1f, 0.02f)
                arcTo(12.02f, 12.02f, 0f, false, false, 14f, 2f)
                close()
                moveToRelative(4.5f, 16f)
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
