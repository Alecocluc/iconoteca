package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClipboardChatEmpty16: ImageVector
    get() {
        if (_ClipboardChatEmpty16 != null) {
            return _ClipboardChatEmpty16!!
        }
        _ClipboardChatEmpty16 = ImageVector.Builder(
            name = "ClipboardChatEmpty16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 1f)
                curveToRelative(0.65f, 0f, 1.2f, 0.42f, 1.41f, 1f)
                horizontalLineToRelative(0.59f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(2.1f)
                curveToRelative(-0.32f, -0.16f, -0.65f, -0.3f, -1f, -0.4f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-0.59f)
                curveToRelative(-0.2f, 0.58f, -0.76f, 1f, -1.41f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.42f, -1f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(0.58f)
                lineToRelative(-0.02f, 0.07f)
                curveToRelative(-0.09f, 0.31f, -0.08f, 0.64f, 0.03f, 0.93f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 13.5f)
                verticalLineToRelative(-10f)
                curveTo(3f, 2.67f, 3.67f, 2f, 4.5f, 2f)
                horizontalLineToRelative(0.58f)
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
                arcToRelative(4.5f, 4.5f, 0f, true, true, -2.13f, 8.46f)
                lineToRelative(-1.73f, 0.52f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.62f, -0.62f)
                lineToRelative(0.52f, -1.73f)
                arcTo(4.5f, 4.5f, 0f, false, true, 10.5f, 6f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3f, 5.31f)
                curveToRelative(0.08f, 0.12f, 0.1f, 0.27f, 0.06f, 0.4f)
                lineToRelative(-0.31f, 1.04f)
                lineToRelative(1.03f, -0.3f)
                lineToRelative(0.1f, -0.03f)
                curveToRelative(0.11f, 0f, 0.22f, 0.02f, 0.3f, 0.07f)
                arcTo(3.5f, 3.5f, 0f, true, false, 10.5f, 7f)
                close()
            }
        }.build()
        return _ClipboardChatEmpty16!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardChatEmpty16: ImageVector? = null
