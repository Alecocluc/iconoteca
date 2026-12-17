package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatMultipleCheckmark20: ImageVector
    get() {
        if (_ChatMultipleCheckmark20 != null) {
            return _ChatMultipleCheckmark20!!
        }
        _ChatMultipleCheckmark20 = ImageVector.Builder(
            name = "ChatMultipleCheckmark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.35f, 6.65f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineTo(8.1f, 10.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineTo(5.65f, 8.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(1.4f, 1.4f)
                lineToRelative(2.9f, -2.9f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveTo(2.04f, 8.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 3.72f, 5.88f)
                lineToRelative(-2.49f, 0.7f)
                arcToRelative(1f, 1f, 0f, false, true, -1.2f, -1.33f)
                lineToRelative(0.8f, -2.08f)
                arcToRelative(6.47f, 6.47f, 0f, false, true, -0.83f, -3.17f)
                close()
                moveTo(8.54f, 3f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -4.7f, 8.37f)
                lineToRelative(0.13f, 0.2f)
                lineTo(3f, 14.12f)
                lineToRelative(2.86f, -0.8f)
                lineToRelative(0.18f, 0.09f)
                arcTo(5.5f, 5.5f, 0f, true, false, 8.54f, 3f)
                close()
                moveTo(6.57f, 15.74f)
                arcToRelative(6.49f, 6.49f, 0f, false, false, 7.71f, 1.64f)
                lineToRelative(2.49f, 0.7f)
                arcToRelative(1f, 1f, 0f, false, false, 1.2f, -1.33f)
                lineToRelative(-0.8f, -2.08f)
                arcToRelative(6.47f, 6.47f, 0f, false, false, -1.37f, -8.04f)
                curveToRelative(0.15f, 0.56f, 0.23f, 1.15f, 0.24f, 1.76f)
                arcToRelative(5.47f, 5.47f, 0f, false, true, 0.16f, 5.98f)
                lineToRelative(-0.13f, 0.2f)
                lineToRelative(0.97f, 2.54f)
                lineToRelative(-2.86f, -0.8f)
                lineToRelative(-0.18f, 0.09f)
                arcToRelative(5.47f, 5.47f, 0f, false, true, -5.67f, -0.4f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -1.76f, -0.26f)
                close()
            }
        }.build()
        return _ChatMultipleCheckmark20!!
    }

@Suppress("ObjectPropertyName")
private var _ChatMultipleCheckmark20: ImageVector? = null
