package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutColumnTwoSplitRight20: ImageVector
    get() {
        if (_LayoutColumnTwoSplitRight20 != null) {
            return _LayoutColumnTwoSplitRight20!!
        }
        _LayoutColumnTwoSplitRight20 = ImageVector.Builder(
            name = "LayoutColumnTwoSplitRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 17f)
                horizontalLineToRelative(-3.5f)
                verticalLineToRelative(-6.5f)
                horizontalLineTo(17f)
                verticalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                close()
                moveToRelative(3f, -7.5f)
                horizontalLineToRelative(-6.5f)
                verticalLineTo(3f)
                horizontalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(3.5f)
                close()
                moveTo(6f, 3f)
                horizontalLineToRelative(3.5f)
                verticalLineToRelative(14f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                close()
            }
        }.build()
        return _LayoutColumnTwoSplitRight20!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnTwoSplitRight20: ImageVector? = null
