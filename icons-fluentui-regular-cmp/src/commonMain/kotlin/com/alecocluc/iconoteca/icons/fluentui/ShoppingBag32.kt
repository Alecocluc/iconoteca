package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShoppingBag32: ImageVector
    get() {
        if (_ShoppingBag32 != null) {
            return _ShoppingBag32!!
        }
        _ShoppingBag32 = ImageVector.Builder(
            name = "ShoppingBag32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 2f)
                arcTo(4.5f, 4.5f, 0f, false, false, 9f, 6.5f)
                verticalLineTo(10f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(13.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 9.5f, 30f)
                horizontalLineToRelative(13f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineTo(12f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-2f)
                verticalLineTo(6.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -7f, -3.74f)
                arcTo(4.48f, 4.48f, 0f, false, false, 13.5f, 2f)
                close()
                moveTo(25f, 12f)
                verticalLineToRelative(13.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                verticalLineTo(12f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(-6.24f, 16f)
                horizontalLineTo(9.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7f, 25.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 0.93f, 0.28f, 1.79f, 0.76f, 2.5f)
                close()
                moveTo(21f, 10f)
                horizontalLineToRelative(-3f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.82f, -0.22f, -1.59f, -0.6f, -2.25f)
                arcTo(2.5f, 2.5f, 0f, false, true, 21f, 6.5f)
                verticalLineTo(10f)
                close()
                moveTo(11f, 6.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineTo(10f)
                horizontalLineToRelative(-5f)
                verticalLineTo(6.5f)
                close()
            }
        }.build()
        return _ShoppingBag32!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBag32: ImageVector? = null
