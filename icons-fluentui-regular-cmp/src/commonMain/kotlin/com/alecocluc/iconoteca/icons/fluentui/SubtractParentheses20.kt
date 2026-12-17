package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SubtractParentheses20: ImageVector
    get() {
        if (_SubtractParentheses20 != null) {
            return _SubtractParentheses20!!
        }
        _SubtractParentheses20 = ImageVector.Builder(
            name = "SubtractParentheses20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.8f, 4.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.6f, -0.8f)
                arcToRelative(7.99f, 7.99f, 0f, false, false, 0f, 12.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, -0.8f)
                arcToRelative(6.99f, 6.99f, 0f, false, true, 0f, -11.2f)
                close()
                moveToRelative(9f, -0.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.6f, 0.8f)
                arcToRelative(6.99f, 6.99f, 0f, false, true, 0f, 11.2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.6f, 0.8f)
                arcToRelative(7.99f, 7.99f, 0f, false, false, 0f, -12.8f)
                close()
                moveTo(6.5f, 9.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _SubtractParentheses20!!
    }

@Suppress("ObjectPropertyName")
private var _SubtractParentheses20: ImageVector? = null
