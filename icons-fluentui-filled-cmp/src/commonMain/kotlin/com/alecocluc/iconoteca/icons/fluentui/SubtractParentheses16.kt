package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SubtractParentheses16: ImageVector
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
                moveTo(4.7f, 3.6f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.9f, -1.2f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, 11.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.9f, -1.2f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -8.8f)
                close()
                moveToRelative(7.5f, -1.2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.9f, 1.2f)
                arcToRelative(5.49f, 5.49f, 0f, false, true, 0f, 8.8f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.9f, 1.2f)
                arcToRelative(6.99f, 6.99f, 0f, false, false, 0f, -11.2f)
                close()
                moveTo(5.75f, 7.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                close()
            }
        }.build()
        return _SubtractParentheses16!!
    }

@Suppress("ObjectPropertyName")
private var _SubtractParentheses16: ImageVector? = null
