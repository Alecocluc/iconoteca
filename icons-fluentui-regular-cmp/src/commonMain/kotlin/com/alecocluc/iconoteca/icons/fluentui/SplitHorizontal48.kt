package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SplitHorizontal48: ImageVector
    get() {
        if (_SplitHorizontal48 != null) {
            return _SplitHorizontal48!!
        }
        _SplitHorizontal48 = ImageVector.Builder(
            name = "SplitHorizontal48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(42.75f, 25.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(37.5f)
                close()
                moveTo(10.5f, 39.75f)
                verticalLineTo(27.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(12.25f)
                curveTo(8f, 42.1f, 9.9f, 44f, 12.25f, 44f)
                horizontalLineToRelative(23.5f)
                curveTo(38.1f, 44f, 40f, 42.1f, 40f, 39.75f)
                verticalLineTo(27.5f)
                horizontalLineToRelative(-2.5f)
                verticalLineToRelative(12.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-23.5f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                close()
                moveTo(40f, 21f)
                verticalLineTo(8.25f)
                curveTo(40f, 5.9f, 38.1f, 4f, 35.75f, 4f)
                horizontalLineToRelative(-23.5f)
                arcTo(4.25f, 4.25f, 0f, false, false, 8f, 8.25f)
                verticalLineTo(21f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(8.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(23.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(21f)
                horizontalLineTo(40f)
                close()
            }
        }.build()
        return _SplitHorizontal48!!
    }

@Suppress("ObjectPropertyName")
private var _SplitHorizontal48: ImageVector? = null
