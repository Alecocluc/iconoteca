package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatMultiple20: ImageVector
    get() {
        if (_ChatMultiple20 != null) {
            return _ChatMultiple20!!
        }
        _ChatMultiple20 = ImageVector.Builder(
            name = "ChatMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.54f, 2f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -5.68f, 9.67f)
                lineToRelative(-0.8f, 2.08f)
                arcToRelative(1f, 1f, 0f, false, false, 1.21f, 1.32f)
                lineToRelative(2.49f, -0.7f)
                arcTo(6.5f, 6.5f, 0f, true, false, 8.54f, 2f)
                close()
                moveToRelative(-5.5f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 3f, 4.9f)
                lineToRelative(-0.18f, -0.09f)
                lineToRelative(-2.86f, 0.8f)
                lineToRelative(0.97f, -2.53f)
                lineToRelative(-0.13f, -0.21f)
                arcToRelative(5.47f, 5.47f, 0f, false, true, -0.8f, -2.87f)
                close()
                moveTo(11.5f, 18f)
                arcToRelative(6.49f, 6.49f, 0f, false, true, -4.93f, -2.26f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 1.76f, 0.26f)
                arcToRelative(5.47f, 5.47f, 0f, false, false, 5.67f, 0.4f)
                lineToRelative(0.18f, -0.09f)
                lineToRelative(2.86f, 0.8f)
                lineToRelative(-0.97f, -2.53f)
                lineToRelative(0.13f, -0.21f)
                arcToRelative(5.47f, 5.47f, 0f, false, false, -0.16f, -5.98f)
                curveToRelative(-0.01f, -0.6f, -0.1f, -1.2f, -0.24f, -1.76f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, 1.38f, 8.04f)
                lineToRelative(0.8f, 2.08f)
                arcToRelative(1f, 1f, 0f, false, true, -1.21f, 1.32f)
                lineToRelative(-2.49f, -0.7f)
                curveToRelative(-0.84f, 0.4f, -1.79f, 0.63f, -2.78f, 0.63f)
                close()
            }
        }.build()
        return _ChatMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _ChatMultiple20: ImageVector? = null
