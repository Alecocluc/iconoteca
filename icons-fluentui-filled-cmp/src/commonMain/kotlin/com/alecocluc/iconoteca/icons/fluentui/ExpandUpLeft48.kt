package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ExpandUpLeft48: ImageVector
    get() {
        if (_ExpandUpLeft48 != null) {
            return _ExpandUpLeft48!!
        }
        _ExpandUpLeft48 = ImageVector.Builder(
            name = "ExpandUpLeft48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(35.75f, 8.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineTo(24f)
                horizontalLineTo(29.25f)
                arcTo(5.25f, 5.25f, 0f, false, false, 24f, 29.25f)
                verticalLineTo(39.5f)
                horizontalLineTo(12.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineToRelative(-7.88f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(7.88f)
                curveTo(6f, 39.2f, 8.8f, 42f, 12.25f, 42f)
                horizontalLineToRelative(23.5f)
                arcTo(6.25f, 6.25f, 0f, false, false, 42f, 35.75f)
                verticalLineToRelative(-23.5f)
                curveTo(42f, 8.8f, 39.2f, 6f, 35.75f, 6f)
                horizontalLineToRelative(-7.88f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(7.88f)
                close()
                moveTo(21f, 7.25f)
                curveTo(21f, 6.56f, 20.44f, 6f, 19.75f, 6f)
                horizontalLineTo(7.25f)
                curveTo(6.56f, 6f, 6f, 6.56f, 6f, 7.25f)
                verticalLineToRelative(12.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-9.48f)
                lineToRelative(10.37f, 10.36f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineTo(10.27f, 8.5f)
                horizontalLineToRelative(9.48f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                close()
            }
        }.build()
        return _ExpandUpLeft48!!
    }

@Suppress("ObjectPropertyName")
private var _ExpandUpLeft48: ImageVector? = null
