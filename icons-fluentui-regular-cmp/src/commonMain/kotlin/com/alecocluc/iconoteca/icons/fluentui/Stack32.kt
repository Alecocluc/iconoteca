package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Stack32: ImageVector
    get() {
        if (_Stack32 != null) {
            return _Stack32!!
        }
        _Stack32 = ImageVector.Builder(
            name = "Stack32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(14f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(10f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(7f)
                close()
                moveToRelative(3f, -1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(5f)
                close()
                moveToRelative(5.17f, 20f)
                arcTo(3f, 3f, 0f, false, false, 13f, 28f)
                horizontalLineToRelative(6f)
                arcToRelative(11f, 11f, 0f, false, false, 11f, -11f)
                verticalLineToRelative(-2f)
                arcToRelative(3f, 3f, 0f, false, false, -2f, -2.83f)
                verticalLineTo(17f)
                arcToRelative(9f, 9f, 0f, false, true, -9f, 9f)
                horizontalLineToRelative(-8.83f)
                close()
                moveTo(9f, 24f)
                arcToRelative(3f, 3f, 0f, false, true, -2.83f, -2f)
                horizontalLineTo(19f)
                arcToRelative(5f, 5f, 0f, false, false, 5f, -5f)
                verticalLineTo(8.17f)
                arcTo(3f, 3f, 0f, false, true, 26f, 11f)
                verticalLineToRelative(6f)
                arcToRelative(7f, 7f, 0f, false, true, -7f, 7f)
                horizontalLineTo(9f)
                close()
            }
        }.build()
        return _Stack32!!
    }

@Suppress("ObjectPropertyName")
private var _Stack32: ImageVector? = null
