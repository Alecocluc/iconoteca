package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatMultipleCheckmark16: ImageVector
    get() {
        if (_ChatMultipleCheckmark16 != null) {
            return _ChatMultipleCheckmark16!!
        }
        _ChatMultipleCheckmark16 = ImageVector.Builder(
            name = "ChatMultipleCheckmark16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.82f, 5.43f)
                arcToRelative(5.97f, 5.97f, 0f, false, true, 0.47f, 6.4f)
                lineToRelative(0.7f, 2.54f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.65f, 0.6f)
                lineTo(12f, 14.2f)
                arcToRelative(5.97f, 5.97f, 0f, false, true, -6.57f, -0.37f)
                arcToRelative(7f, 7f, 0f, false, false, 2.66f, 0.1f)
                arcToRelative(5.02f, 5.02f, 0f, false, false, 3.58f, -0.7f)
                curveToRelative(0.14f, -0.08f, 0.28f, -0.08f, 0.43f, -0.05f)
                lineToRelative(1.67f, 0.56f)
                lineToRelative(-0.5f, -1.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.05f, -0.39f)
                arcToRelative(4.97f, 4.97f, 0f, false, false, 0.6f, -3.42f)
                arcToRelative(7.06f, 7.06f, 0f, false, false, -0.1f, -2.66f)
                close()
                moveTo(7f, 1f)
                arcToRelative(6f, 6f, 0f, true, true, -3f, 11.2f)
                lineToRelative(-2.34f, 0.77f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.64f, -0.6f)
                lineToRelative(0.69f, -2.54f)
                arcTo(6f, 6f, 0f, false, true, 7f, 1f)
                close()
                moveToRelative(2.35f, 4.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(6f, 7.79f)
                lineTo(4.85f, 6.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _ChatMultipleCheckmark16!!
    }

@Suppress("ObjectPropertyName")
private var _ChatMultipleCheckmark16: ImageVector? = null
