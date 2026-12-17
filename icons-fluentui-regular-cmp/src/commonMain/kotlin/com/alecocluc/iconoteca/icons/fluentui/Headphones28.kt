package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Headphones28: ImageVector
    get() {
        if (_Headphones28 != null) {
            return _Headphones28!!
        }
        _Headphones28 = ImageVector.Builder(
            name = "Headphones28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 26f)
                horizontalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.88f)
                verticalLineTo(17f)
                arcToRelative(1f, 1f, 0f, false, true, 0.88f, -1f)
                horizontalLineToRelative(5.62f)
                verticalLineToRelative(-2f)
                arcToRelative(10.5f, 10.5f, 0f, true, false, -21f, 0f)
                verticalLineToRelative(2f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineToRelative(-8f)
                arcToRelative(12f, 12f, 0f, true, true, 24f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, true, -3.8f, 4f)
                horizontalLineTo(19f)
                horizontalLineToRelative(3f)
                close()
                moveTo(8.5f, 17.5f)
                horizontalLineToRelative(-5f)
                verticalLineTo(22f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6f, 24.5f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(16f, 0f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(7f)
                horizontalLineTo(22f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-4.5f)
                close()
            }
        }.build()
        return _Headphones28!!
    }

@Suppress("ObjectPropertyName")
private var _Headphones28: ImageVector? = null
