package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShoppingBagAdd16: ImageVector
    get() {
        if (_ShoppingBagAdd16 != null) {
            return _ShoppingBagAdd16!!
        }
        _ShoppingBagAdd16 = ImageVector.Builder(
            name = "ShoppingBagAdd16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-0.5f)
                curveTo(3.67f, 5f, 3f, 5.67f, 3f, 6.5f)
                verticalLineTo(13f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(2.26f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -0.66f, -1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.5f, 0f, 1f, 0.07f, 1.47f, 0.2f)
                arcTo(1.5f, 1.5f, 0f, false, false, 11.5f, 5f)
                horizontalLineTo(11f)
                verticalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, false, -3f, -1.73f)
                arcTo(2f, 2f, 0f, false, false, 5f, 3f)
                close()
                moveToRelative(1f, 2f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(3f, 0f)
                verticalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, false, -0.25f, -0.97f)
                arcTo(1f, 1f, 0f, false, true, 10f, 3f)
                verticalLineToRelative(2f)
                horizontalLineTo(9f)
                close()
                moveToRelative(7f, 6.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(11f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(11f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(12f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(12f)
                verticalLineTo(9.5f)
                close()
            }
        }.build()
        return _ShoppingBagAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBagAdd16: ImageVector? = null
