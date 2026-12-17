package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SubtractParentheses32: ImageVector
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
                moveTo(8.56f, 7.23f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.62f, -1.9f)
                arcToRelative(13.97f, 13.97f, 0f, false, false, 0f, 21.34f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 1.62f, -1.9f)
                arcToRelative(11.47f, 11.47f, 0f, false, true, 0f, -17.54f)
                close()
                moveToRelative(16.5f, -1.9f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.62f, 1.9f)
                arcToRelative(11.47f, 11.47f, 0f, false, true, 0f, 17.54f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.62f, 1.9f)
                arcToRelative(13.97f, 13.97f, 0f, false, false, 0f, -21.34f)
                close()
                moveToRelative(-14.81f, 9.42f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(11.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-11.5f)
                close()
            }
        }.build()
        return _SubtractParentheses32!!
    }

@Suppress("ObjectPropertyName")
private var _SubtractParentheses32: ImageVector? = null
