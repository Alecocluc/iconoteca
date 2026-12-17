package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Table32: ImageVector
    get() {
        if (_Table32 != null) {
            return _Table32!!
        }
        _Table32 = ImageVector.Builder(
            name = "Table32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 9f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                horizontalLineToRelative(14f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, 5f)
                verticalLineToRelative(14f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, 5f)
                horizontalLineTo(9f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, -5f)
                verticalLineTo(9f)
                close()
                moveToRelative(5f, -3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(5f)
                verticalLineTo(6f)
                horizontalLineTo(9f)
                close()
                moveToRelative(4f, 0f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(6f)
                verticalLineTo(6f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(0f, 7f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(-2f, 6f)
                verticalLineToRelative(-6f)
                horizontalLineTo(6f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(-5f, 2f)
                verticalLineToRelative(2f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-5f)
                horizontalLineTo(6f)
                close()
                moveToRelative(7f, 0f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(8f, 0f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(2f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(5f, -2f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(5f)
                close()
                moveTo(21f, 6f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                verticalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _Table32!!
    }

@Suppress("ObjectPropertyName")
private var _Table32: ImageVector? = null
