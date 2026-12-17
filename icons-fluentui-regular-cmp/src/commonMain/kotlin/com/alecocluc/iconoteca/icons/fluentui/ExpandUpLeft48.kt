package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ExpandUpLeft48: ImageVector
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
                moveTo(39.5f, 12.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineToRelative(-7.88f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(7.88f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(42f, 39.2f, 39.2f, 42f, 35.75f, 42f)
                horizontalLineToRelative(-23.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineToRelative(-7.88f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                verticalLineToRelative(7.88f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineTo(24f)
                verticalLineTo(29.25f)
                curveToRelative(0f, -2.9f, 2.35f, -5.25f, 5.25f, -5.25f)
                horizontalLineTo(39.5f)
                verticalLineTo(12.25f)
                close()
                moveToRelative(0f, 14.25f)
                horizontalLineTo(29.25f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -2.75f, 2.75f)
                verticalLineTo(39.5f)
                horizontalLineToRelative(9.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, -3.75f)
                verticalLineTo(26.5f)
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
