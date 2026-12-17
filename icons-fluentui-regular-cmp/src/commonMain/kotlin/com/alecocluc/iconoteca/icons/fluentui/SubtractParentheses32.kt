package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SubtractParentheses32: ImageVector
    get() {
        if (_SubtractParentheses32 != null) {
            return _SubtractParentheses32!!
        }
        _SubtractParentheses32 = ImageVector.Builder(
            name = "SubtractParentheses32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.62f, 6.54f)
                arcToRelative(1f, 1f, 0f, true, false, -1.24f, -1.58f)
                arcToRelative(13.98f, 13.98f, 0f, false, false, 0f, 22.08f)
                arcToRelative(1f, 1f, 0f, true, false, 1.24f, -1.58f)
                arcToRelative(11.98f, 11.98f, 0f, false, true, 0f, -18.92f)
                close()
                moveToRelative(16f, -1.58f)
                arcToRelative(1f, 1f, 0f, true, false, -1.24f, 1.58f)
                arcToRelative(11.98f, 11.98f, 0f, false, true, 0f, 18.92f)
                arcToRelative(1f, 1f, 0f, true, false, 1.24f, 1.58f)
                arcToRelative(13.98f, 13.98f, 0f, false, false, 0f, -22.08f)
                close()
                moveTo(10f, 15f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(10f)
                close()
            }
        }.build()
        return _SubtractParentheses32!!
    }

@Suppress("ObjectPropertyName")
private var _SubtractParentheses32: ImageVector? = null
