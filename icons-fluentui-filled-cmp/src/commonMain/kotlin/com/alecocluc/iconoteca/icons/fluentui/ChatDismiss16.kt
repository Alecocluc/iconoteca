package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatDismiss16: ImageVector
    get() {
        if (_ChatDismiss16 != null) {
            return _ChatDismiss16!!
        }
        _ChatDismiss16 = ImageVector.Builder(
            name = "ChatDismiss16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, true, true, -3.54f, 13.04f)
                lineToRelative(-2.8f, 0.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, -0.63f)
                lineToRelative(0.93f, -2.8f)
                arcTo(7f, 7f, 0f, false, true, 8f, 1f)
                close()
                moveToRelative(2.35f, 4.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(8f, 7.29f)
                lineTo(6.35f, 5.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(7.29f, 8f)
                lineTo(5.65f, 9.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(8f, 8.71f)
                lineToRelative(1.65f, 1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(8.71f, 8f)
                lineToRelative(1.64f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _ChatDismiss16!!
    }

@Suppress("ObjectPropertyName")
private var _ChatDismiss16: ImageVector? = null
