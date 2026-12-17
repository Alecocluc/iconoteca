package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SubtractParentheses28: ImageVector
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
                moveTo(7.64f, 6.29f)
                arcToRelative(1f, 1f, 0f, true, false, -1.28f, -1.55f)
                arcToRelative(11.98f, 11.98f, 0f, false, false, 0f, 18.52f)
                arcToRelative(1f, 1f, 0f, false, false, 1.28f, -1.55f)
                arcToRelative(9.98f, 9.98f, 0f, false, true, 0f, -15.42f)
                close()
                moveToRelative(14f, -1.55f)
                arcToRelative(1f, 1f, 0f, true, false, -1.28f, 1.55f)
                arcToRelative(9.98f, 9.98f, 0f, false, true, 0f, 15.42f)
                arcToRelative(1f, 1f, 0f, false, false, 1.28f, 1.55f)
                arcToRelative(11.98f, 11.98f, 0f, false, false, 0f, -18.52f)
                close()
                moveTo(9f, 13f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(9f)
                close()
            }
        }.build()
        return _SubtractParentheses28!!
    }

@Suppress("ObjectPropertyName")
private var _SubtractParentheses28: ImageVector? = null
