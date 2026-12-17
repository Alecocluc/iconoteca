package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClipboardChatEmpty28: ImageVector
    get() {
        if (_ClipboardChatEmpty28 != null) {
            return _ClipboardChatEmpty28!!
        }
        _ClipboardChatEmpty28 = ImageVector.Builder(
            name = "ClipboardChatEmpty28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 2f)
                curveToRelative(1.2f, 0f, 2.22f, 0.86f, 2.45f, 2f)
                horizontalLineToRelative(1.8f)
                arcTo(2.75f, 2.75f, 0f, false, true, 23f, 6.75f)
                verticalLineToRelative(3.77f)
                arcTo(9f, 9f, 0f, false, false, 9.91f, 21.95f)
                lineToRelative(-0.84f, 2.8f)
                curveToRelative(-0.12f, 0.42f, -0.08f, 0.86f, 0.1f, 1.25f)
                horizontalLineTo(7.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5f, 23.25f)
                verticalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 7.75f, 4f)
                horizontalLineToRelative(1.8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 12f, 2f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(-4f, 1.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(6f, 6.5f)
                arcToRelative(8f, 8f, 0f, true, true, -3.85f, 15.01f)
                lineToRelative(-3.18f, 0.96f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.94f, -0.94f)
                lineToRelative(0.96f, -3.18f)
                arcTo(8f, 8f, 0f, false, true, 18f, 10f)
                close()
            }
        }.build()
        return _ClipboardChatEmpty28!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardChatEmpty28: ImageVector? = null
