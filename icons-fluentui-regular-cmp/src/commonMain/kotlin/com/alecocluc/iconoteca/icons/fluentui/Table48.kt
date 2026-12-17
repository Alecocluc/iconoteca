package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Table48: ImageVector
    get() {
        if (_Table48 != null) {
            return _Table48!!
        }
        _Table48 = ImageVector.Builder(
            name = "Table48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(35.75f, 6f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(42f, 39.2f, 39.2f, 42f, 35.75f, 42f)
                horizontalLineToRelative(-23.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineToRelative(-23.5f)
                curveTo(6f, 8.8f, 8.8f, 6f, 12.25f, 6f)
                horizontalLineToRelative(23.5f)
                close()
                moveTo(8.5f, 19.5f)
                verticalLineToRelative(9f)
                horizontalLineTo(17f)
                verticalLineToRelative(-9f)
                horizontalLineTo(8.5f)
                close()
                moveToRelative(0f, 11.5f)
                verticalLineToRelative(4.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineTo(17f)
                verticalLineTo(31f)
                horizontalLineTo(8.5f)
                close()
                moveToRelative(11f, 8.5f)
                horizontalLineToRelative(9f)
                verticalLineTo(31f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(8.5f)
                close()
                moveToRelative(11.5f, 0f)
                horizontalLineToRelative(4.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, -3.75f)
                verticalLineTo(31f)
                horizontalLineTo(31f)
                verticalLineToRelative(8.5f)
                close()
                moveToRelative(8.5f, -11f)
                verticalLineToRelative(-9f)
                horizontalLineTo(31f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(8.5f)
                close()
                moveToRelative(0f, -11.5f)
                verticalLineToRelative(-4.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineTo(31f)
                verticalLineTo(17f)
                horizontalLineToRelative(8.5f)
                close()
                moveToRelative(-11f, -8.5f)
                horizontalLineToRelative(-9f)
                verticalLineTo(17f)
                horizontalLineToRelative(9f)
                verticalLineTo(8.5f)
                close()
                moveTo(17f, 8.5f)
                horizontalLineToRelative(-4.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineTo(17f)
                horizontalLineTo(17f)
                verticalLineTo(8.5f)
                close()
                moveToRelative(11.5f, 20f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(9f)
                close()
            }
        }.build()
        return _Table48!!
    }

@Suppress("ObjectPropertyName")
private var _Table48: ImageVector? = null
