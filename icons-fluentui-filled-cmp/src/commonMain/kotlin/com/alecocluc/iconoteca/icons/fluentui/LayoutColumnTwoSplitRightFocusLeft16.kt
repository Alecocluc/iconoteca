package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutColumnTwoSplitRightFocusLeft16: ImageVector
    get() {
        if (_LayoutColumnTwoSplitRightFocusLeft16 != null) {
            return _LayoutColumnTwoSplitRightFocusLeft16!!
        }
        _LayoutColumnTwoSplitRightFocusLeft16 = ImageVector.Builder(
            name = "LayoutColumnTwoSplitRightFocusLeft16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                close()
                moveTo(8f, 3f)
                verticalLineToRelative(4.5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(8f)
                close()
                moveToRelative(0f, 5.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _LayoutColumnTwoSplitRightFocusLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnTwoSplitRightFocusLeft16: ImageVector? = null
