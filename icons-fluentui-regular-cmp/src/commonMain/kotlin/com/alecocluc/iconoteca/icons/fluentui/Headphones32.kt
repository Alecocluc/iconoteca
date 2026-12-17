package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Headphones32: ImageVector
    get() {
        if (_Headphones32 != null) {
            return _Headphones32!!
        }
        _Headphones32 = ImageVector.Builder(
            name = "Headphones32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 4f)
                arcTo(11.5f, 11.5f, 0f, false, false, 4f, 15.5f)
                verticalLineTo(18f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 25.5f)
                verticalLineToRelative(-10f)
                arcToRelative(13.5f, 13.5f, 0f, false, true, 27f, 0f)
                verticalLineToRelative(10f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineTo(20f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(19f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-2.5f)
                arcTo(11.5f, 11.5f, 0f, false, false, 15.5f, 4f)
                close()
                moveTo(27f, 20f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(20f)
                close()
                moveTo(4f, 20f)
                verticalLineToRelative(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 28f)
                horizontalLineTo(10f)
                verticalLineToRelative(-8f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _Headphones32!!
    }

@Suppress("ObjectPropertyName")
private var _Headphones32: ImageVector? = null
