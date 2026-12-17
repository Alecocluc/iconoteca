package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClipboardChatEmpty32: ImageVector
    get() {
        if (_ClipboardChatEmpty32 != null) {
            return _ClipboardChatEmpty32!!
        }
        _ClipboardChatEmpty32 = ImageVector.Builder(
            name = "ClipboardChatEmpty32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 2f)
                arcToRelative(3f, 3f, 0f, false, true, 2.83f, 2f)
                horizontalLineToRelative(1.67f)
                arcTo(3.5f, 3.5f, 0f, false, true, 27f, 7.5f)
                verticalLineToRelative(4.88f)
                curveToRelative(-0.62f, -0.43f, -1.3f, -0.8f, -2f, -1.09f)
                verticalLineTo(7.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-1.67f)
                arcTo(3f, 3f, 0f, false, true, 19f, 8f)
                horizontalLineToRelative(-6f)
                arcToRelative(3f, 3f, 0f, false, true, -2.83f, -2f)
                horizontalLineTo(8.5f)
                curveTo(7.67f, 6f, 7f, 6.67f, 7f, 7.5f)
                verticalLineToRelative(19f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(2.19f)
                lineToRelative(-0.08f, 0.28f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0.1f, 1.72f)
                horizontalLineTo(8.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 5f, 26.5f)
                verticalLineToRelative(-19f)
                arcTo(3.5f, 3.5f, 0f, false, true, 8.5f, 4f)
                horizontalLineToRelative(1.67f)
                arcTo(3f, 3f, 0f, false, true, 13f, 2f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(-6f, 2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(8f, 8f)
                arcToRelative(9f, 9f, 0f, true, true, -4.27f, 16.92f)
                lineToRelative(-3.44f, 1.04f)
                arcToRelative(1f, 1f, 0f, false, true, -1.25f, -1.25f)
                lineToRelative(1.04f, -3.44f)
                arcTo(9f, 9f, 0f, false, true, 21f, 12f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(7f, 7f, 0f, false, false, -5.99f, 10.63f)
                arcToRelative(1f, 1f, 0f, false, true, 0.1f, 0.8f)
                lineToRelative(-0.62f, 2.08f)
                lineToRelative(2.08f, -0.63f)
                arcToRelative(1f, 1f, 0f, false, true, 0.8f, 0.1f)
                arcTo(7f, 7f, 0f, true, false, 21f, 14f)
                close()
            }
        }.build()
        return _ClipboardChatEmpty32!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardChatEmpty32: ImageVector? = null
