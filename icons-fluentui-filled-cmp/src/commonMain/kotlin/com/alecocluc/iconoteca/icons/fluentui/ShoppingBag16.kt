package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShoppingBag16: ImageVector
    get() {
        if (_ShoppingBag16 != null) {
            return _ShoppingBag16!!
        }
        _ShoppingBag16 = ImageVector.Builder(
            name = "ShoppingBag16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 5f)
                verticalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, 3f, -1.73f)
                arcTo(2f, 2f, 0f, false, true, 11f, 3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(7f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.25f, -0.97f)
                arcTo(2f, 2f, 0f, false, true, 9f, 3f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.56f, 0.19f, 1.08f, 0.5f, 1.5f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6.5f)
                curveTo(3f, 5.67f, 3.67f, 5f, 4.5f, 5f)
                horizontalLineTo(5f)
                close()
                moveToRelative(2f, -3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
            }
        }.build()
        return _ShoppingBag16!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBag16: ImageVector? = null
