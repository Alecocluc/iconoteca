package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutColumnTwoSplitRightFocusLeft20: ImageVector
    get() {
        if (_LayoutColumnTwoSplitRightFocusLeft20 != null) {
            return _LayoutColumnTwoSplitRightFocusLeft20!!
        }
        _LayoutColumnTwoSplitRightFocusLeft20 = ImageVector.Builder(
            name = "LayoutColumnTwoSplitRightFocusLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                close()
                moveToRelative(7f, -2f)
                verticalLineToRelative(5.5f)
                horizontalLineToRelative(6f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(0f, 6.5f)
                verticalLineTo(16f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-3.5f)
                horizontalLineToRelative(-6f)
                close()
            }
        }.build()
        return _LayoutColumnTwoSplitRightFocusLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnTwoSplitRightFocusLeft20: ImageVector? = null
