package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShoppingBag16: ImageVector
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
                verticalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6.5f)
                curveTo(3f, 5.67f, 3.67f, 5f, 4.5f, 5f)
                horizontalLineTo(5f)
                close()
                moveToRelative(1f, -2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                close()
                moveToRelative(5f, 11f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(10f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                close()
                moveTo(9f, 6f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(4.27f)
                arcTo(2f, 2f, 0f, false, true, 9f, 13f)
                verticalLineTo(6f)
                close()
                moveToRelative(0f, -3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.25f, -0.97f)
                arcTo(2f, 2f, 0f, false, true, 9f, 3f)
                close()
            }
        }.build()
        return _ShoppingBag16!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBag16: ImageVector? = null
