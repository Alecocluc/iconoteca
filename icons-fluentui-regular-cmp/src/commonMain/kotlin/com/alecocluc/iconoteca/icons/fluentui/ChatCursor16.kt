package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatCursor16: ImageVector
    get() {
        if (_ChatCursor16 != null) {
            return _ChatCursor16!!
        }
        _ChatCursor16 = ImageVector.Builder(
            name = "ChatCursor16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.01f, 7.64f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.22f, -0.47f)
                lineToRelative(5.5f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.48f, 1.33f)
                horizontalLineToRelative(-2.99f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.2f)
                lineToRelative(-1.51f, 2f)
                arcTo(0.75f, 0.75f, 0f, false, true, 8f, 14.75f)
                verticalLineToRelative(-7f)
                lineToRelative(0.01f, -0.11f)
                close()
                moveTo(7f, 1f)
                arcToRelative(6f, 6f, 0f, false, true, 5.74f, 7.75f)
                lineToRelative(-0.85f, -0.7f)
                arcTo(5.02f, 5.02f, 0f, false, false, 7f, 2f)
                arcToRelative(5f, 5f, 0f, false, false, -4.32f, 7.51f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.05f, 0.39f)
                lineToRelative(-0.5f, 1.83f)
                lineToRelative(1.67f, -0.56f)
                curveToRelative(0.15f, -0.03f, 0.29f, -0.03f, 0.43f, 0.05f)
                curveToRelative(0.77f, 0.5f, 1.69f, 0.78f, 2.67f, 0.78f)
                verticalLineToRelative(1f)
                curveToRelative(-1.1f, 0f, -2.12f, -0.3f, -3f, -0.8f)
                lineToRelative(-2.34f, 0.77f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.64f, -0.6f)
                lineToRelative(0.69f, -2.54f)
                arcTo(6f, 6f, 0f, false, true, 7f, 1f)
                close()
            }
        }.build()
        return _ChatCursor16!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCursor16: ImageVector? = null
