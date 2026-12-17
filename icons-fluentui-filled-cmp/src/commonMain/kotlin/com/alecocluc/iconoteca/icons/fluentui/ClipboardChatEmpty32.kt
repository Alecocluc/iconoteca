package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClipboardChatEmpty32: ImageVector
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
                arcTo(10.5f, 10.5f, 0f, false, false, 11.47f, 25.4f)
                lineToRelative(-0.86f, 2.88f)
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
            }
        }.build()
        return _ClipboardChatEmpty32!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardChatEmpty32: ImageVector? = null
