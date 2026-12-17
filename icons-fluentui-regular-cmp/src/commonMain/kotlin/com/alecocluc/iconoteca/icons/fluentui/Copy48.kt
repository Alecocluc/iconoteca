package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Copy48: ImageVector
    get() {
        if (_Copy48 != null) {
            return _Copy48!!
        }
        _Copy48 = ImageVector.Builder(
            name = "Copy48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 16.5f)
                horizontalLineToRelative(-4.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineToRelative(15.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(10.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.74f, -3.5f)
                horizontalLineTo(29f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, -6.24f, 6f)
                horizontalLineToRelative(-10.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineToRelative(-15.5f)
                curveTo(6f, 16.8f, 8.8f, 14f, 12.25f, 14f)
                horizontalLineTo(17f)
                verticalLineToRelative(2.5f)
                close()
                moveTo(35.75f, 6f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineToRelative(15.5f)
                curveTo(42f, 31.2f, 39.2f, 34f, 35.75f, 34f)
                horizontalLineToRelative(-10.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 19f, 27.75f)
                verticalLineToRelative(-15.5f)
                curveTo(19f, 8.8f, 21.8f, 6f, 25.25f, 6f)
                horizontalLineToRelative(10.5f)
                close()
                moveToRelative(-10.5f, 2.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineToRelative(15.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(10.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, -3.75f)
                verticalLineToRelative(-15.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineToRelative(-10.5f)
                close()
            }
        }.build()
        return _Copy48!!
    }

@Suppress("ObjectPropertyName")
private var _Copy48: ImageVector? = null
