package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Stream32: ImageVector
    get() {
        if (_Stream32 != null) {
            return _Stream32!!
        }
        _Stream32 = ImageVector.Builder(
            name = "Stream32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.5f, 3f)
                curveTo(14.7f, 3f, 10f, 7.7f, 10f, 13.5f)
                verticalLineToRelative(1f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 17f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(3.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-1f)
                curveTo(12f, 8.8f, 15.8f, 5f, 20.5f, 5f)
                horizontalLineTo(23f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-2.5f)
                close()
                moveToRelative(-6f, 11.5f)
                arcTo(6.5f, 6.5f, 0f, false, true, 21f, 8f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-7f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.5f)
                verticalLineToRelative(2f)
                arcTo(7.5f, 7.5f, 0f, false, true, 9f, 24f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(5f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 5.5f, -5.5f)
                verticalLineToRelative(-2f)
                close()
                moveTo(9f, 27f)
                horizontalLineToRelative(1.16f)
                arcTo(8.84f, 8.84f, 0f, false, false, 19f, 18.16f)
                verticalLineTo(16f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2.31f)
                arcTo(10.84f, 10.84f, 0f, false, true, 10.16f, 29f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                close()
            }
        }.build()
        return _Stream32!!
    }

@Suppress("ObjectPropertyName")
private var _Stream32: ImageVector? = null
