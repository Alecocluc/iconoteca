package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutColumnTwoSplitLeftFocusTopLeft24: ImageVector
    get() {
        if (_LayoutColumnTwoSplitLeftFocusTopLeft24 != null) {
            return _LayoutColumnTwoSplitLeftFocusTopLeft24!!
        }
        _LayoutColumnTwoSplitLeftFocusTopLeft24 = ImageVector.Builder(
            name = "LayoutColumnTwoSplitLeftFocusTopLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                close()
                moveToRelative(1.5f, 11.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(5f)
                verticalLineTo(12f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(5.75f)
                close()
                moveToRelative(8.25f, 1.75f)
                horizontalLineToRelative(5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(15f)
                close()
            }
        }.build()
        return _LayoutColumnTwoSplitLeftFocusTopLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnTwoSplitLeftFocusTopLeft24: ImageVector? = null
