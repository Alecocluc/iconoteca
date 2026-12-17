package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SubtractParentheses16: ImageVector
    get() {
        if (_SubtractParentheses16 != null) {
            return _SubtractParentheses16!!
        }
        _SubtractParentheses16 = ImageVector.Builder(
            name = "SubtractParentheses16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.77f, 2.94f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.54f, -0.84f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, 11.8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.54f, -0.84f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -10.12f)
                close()
                moveToRelative(7f, -0.84f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.54f, 0.84f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 10.12f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.54f, 0.84f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, -11.8f)
                close()
                moveTo(5.5f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _SubtractParentheses16!!
    }

@Suppress("ObjectPropertyName")
private var _SubtractParentheses16: ImageVector? = null
