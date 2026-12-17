package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatCursor20: ImageVector
    get() {
        if (_ChatCursor20 != null) {
            return _ChatCursor20!!
        }
        _ChatCursor20 = ImageVector.Builder(
            name = "ChatCursor20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(6f, 6f, 0f, false, false, -5.27f, 8.87f)
                lineToRelative(-0.71f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.64f, 0.6f)
                lineTo(5f, 12.2f)
                arcToRelative(5.97f, 5.97f, 0f, false, false, 4f, 0.73f)
                verticalLineTo(11.9f)
                arcToRelative(5.02f, 5.02f, 0f, false, true, -3.67f, -0.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.43f, -0.06f)
                lineToRelative(-1.66f, 0.56f)
                lineToRelative(0.51f, -1.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.05f, -0.39f)
                arcToRelative(5f, 5f, 0f, true, true, 9.15f, -1.32f)
                lineToRelative(0.83f, 0.7f)
                arcTo(6f, 6f, 0f, false, false, 8f, 1f)
                close()
                moveToRelative(2f, 7.75f)
                verticalLineToRelative(9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.37f, 0.42f)
                lineToRelative(1.98f, -2.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.42f, -0.22f)
                horizontalLineToRelative(3.48f)
                curveToRelative(0.7f, 0f, 1.02f, -0.87f, 0.49f, -1.32f)
                lineToRelative(-6.5f, -5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.24f, 0.57f)
                close()
            }
        }.build()
        return _ChatCursor20!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCursor20: ImageVector? = null
