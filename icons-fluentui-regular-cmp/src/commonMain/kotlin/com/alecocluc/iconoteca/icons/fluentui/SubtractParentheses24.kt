package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SubtractParentheses24: ImageVector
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
                moveTo(6.72f, 5.34f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.93f, -1.18f)
                arcToRelative(9.98f, 9.98f, 0f, false, false, 0f, 15.68f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.93f, -1.18f)
                arcToRelative(8.48f, 8.48f, 0f, false, true, 0f, -13.32f)
                close()
                moveToRelative(11.5f, -1.18f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.94f, 1.18f)
                arcToRelative(8.48f, 8.48f, 0f, false, true, 0f, 13.32f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.93f, 1.18f)
                arcToRelative(9.98f, 9.98f, 0f, false, false, 0f, -15.68f)
                close()
                moveTo(7.74f, 11.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-8.5f)
                close()
            }
        }.build()
        return _SubtractParentheses24!!
    }

@Suppress("ObjectPropertyName")
private var _SubtractParentheses24: ImageVector? = null
