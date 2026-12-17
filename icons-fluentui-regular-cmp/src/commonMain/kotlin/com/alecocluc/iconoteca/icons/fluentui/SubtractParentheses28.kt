package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SubtractParentheses28: ImageVector
    get() {
        if (_SubtractParentheses28 != null) {
            return _SubtractParentheses28!!
        }
        _SubtractParentheses28 = ImageVector.Builder(
            name = "SubtractParentheses28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.7f, 5.6f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.9f, -1.2f)
                arcToRelative(11.98f, 11.98f, 0f, false, false, 0f, 19.2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.9f, -1.2f)
                arcToRelative(10.48f, 10.48f, 0f, false, true, 0f, -16.8f)
                close()
                moveToRelative(13.5f, -1.2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.9f, 1.2f)
                arcToRelative(10.48f, 10.48f, 0f, false, true, 0.23f, 16.62f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.94f, 1.17f)
                arcTo(11.98f, 11.98f, 0f, false, false, 21.2f, 4.4f)
                close()
                moveTo(8.75f, 13.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(8.75f)
                close()
            }
        }.build()
        return _SubtractParentheses28!!
    }

@Suppress("ObjectPropertyName")
private var _SubtractParentheses28: ImageVector? = null
