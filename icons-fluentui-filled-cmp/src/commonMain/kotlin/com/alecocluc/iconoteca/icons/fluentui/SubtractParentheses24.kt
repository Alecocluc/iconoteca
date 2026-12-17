package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SubtractParentheses24: ImageVector
    get() {
        if (_SubtractParentheses24 != null) {
            return _SubtractParentheses24!!
        }
        _SubtractParentheses24 = ImageVector.Builder(
            name = "SubtractParentheses24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.67f, 6.04f)
                arcToRelative(1f, 1f, 0f, true, false, -1.34f, -1.5f)
                arcToRelative(9.98f, 9.98f, 0f, false, false, 0.38f, 15.24f)
                arcToRelative(1f, 1f, 0f, false, false, 1.26f, -1.56f)
                arcToRelative(7.98f, 7.98f, 0f, false, true, -0.3f, -12.18f)
                close()
                moveToRelative(12f, -1.5f)
                arcToRelative(1f, 1f, 0f, true, false, -1.34f, 1.5f)
                arcToRelative(7.98f, 7.98f, 0f, false, true, 0f, 11.92f)
                arcToRelative(1f, 1f, 0f, false, false, 1.34f, 1.5f)
                arcToRelative(9.98f, 9.98f, 0f, false, false, 0f, -14.91f)
                close()
                moveTo(7f, 12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
        }.build()
        return _SubtractParentheses24!!
    }

@Suppress("ObjectPropertyName")
private var _SubtractParentheses24: ImageVector? = null
