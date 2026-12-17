package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableDefault32: ImageVector
    get() {
        if (_TableDefault32 != null) {
            return _TableDefault32!!
        }
        _TableDefault32 = ImageVector.Builder(
            name = "TableDefault32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 29f)
                horizontalLineToRelative(2.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineTo(22f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(7f)
                close()
                moveToRelative(0f, -9f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(-2f, -8f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(2f, -2f)
                horizontalLineToRelative(7f)
                verticalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                horizontalLineTo(22f)
                verticalLineToRelative(7f)
                close()
                moveToRelative(-2f, -7f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-8f)
                verticalLineTo(3f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(0f, 19f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(-10f, -2f)
                verticalLineToRelative(-8f)
                horizontalLineTo(3f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(0f, -10f)
                verticalLineTo(3f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(0f, 19f)
                verticalLineToRelative(-7f)
                horizontalLineTo(3f)
                verticalLineToRelative(2.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineTo(10f)
                close()
            }
        }.build()
        return _TableDefault32!!
    }

@Suppress("ObjectPropertyName")
private var _TableDefault32: ImageVector? = null
