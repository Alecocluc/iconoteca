package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SubtractParentheses20: ImageVector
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
                moveTo(5.77f, 5.07f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.98f, -1.14f)
                arcToRelative(7.98f, 7.98f, 0f, false, false, 0f, 12.14f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.98f, -1.14f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, 0f, -9.86f)
                close()
                moveToRelative(9.44f, -1.14f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.98f, 1.14f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, 0f, 9.86f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.98f, 1.14f)
                arcToRelative(7.98f, 7.98f, 0f, false, false, 0f, -12.14f)
                close()
                moveTo(6.75f, 9.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _SubtractParentheses20!!
    }

@Suppress("ObjectPropertyName")
private var _SubtractParentheses20: ImageVector? = null
