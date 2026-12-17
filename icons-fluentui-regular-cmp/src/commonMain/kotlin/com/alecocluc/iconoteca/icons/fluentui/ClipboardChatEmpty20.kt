package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClipboardChatEmpty20: ImageVector
    get() {
        if (_ClipboardChatEmpty20 != null) {
            return _ClipboardChatEmpty20!!
        }
        _ClipboardChatEmpty20 = ImageVector.Builder(
            name = "ClipboardChatEmpty20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 2f)
                curveToRelative(0.65f, 0f, 1.2f, 0.42f, 1.41f, 1f)
                horizontalLineToRelative(1.59f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(2.52f)
                curveToRelative(-0.32f, -0.2f, -0.65f, -0.38f, -1f, -0.52f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-1.59f)
                curveToRelative(-0.2f, 0.58f, -0.76f, 1f, -1.41f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.42f, -1f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(0.58f)
                lineToRelative(-0.02f, 0.07f)
                curveToRelative(-0.09f, 0.31f, -0.08f, 0.63f, 0.03f, 0.93f)
                horizontalLineTo(5.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 16.5f)
                verticalLineToRelative(-12f)
                curveTo(4f, 3.67f, 4.67f, 3f, 5.5f, 3f)
                horizontalLineToRelative(1.58f)
                curveToRelative(0.21f, -0.58f, 0.77f, -1f, 1.42f, -1f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(-3f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(4f, 4f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -2.65f, 10.32f)
                lineToRelative(-2.2f, 0.66f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, -0.62f)
                lineToRelative(0.66f, -2.21f)
                arcTo(5.5f, 5.5f, 0f, false, true, 12.5f, 7f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -3.85f, 6.83f)
                curveToRelative(0.07f, 0.12f, 0.1f, 0.27f, 0.05f, 0.4f)
                lineToRelative(-0.45f, 1.52f)
                lineToRelative(1.51f, -0.45f)
                lineToRelative(0.1f, -0.02f)
                curveToRelative(0.11f, -0.01f, 0.22f, 0.01f, 0.3f, 0.07f)
                arcTo(4.5f, 4.5f, 0f, true, false, 12.5f, 8f)
                close()
            }
        }.build()
        return _ClipboardChatEmpty20!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardChatEmpty20: ImageVector? = null
