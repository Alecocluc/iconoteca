package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShoppingBag24: ImageVector
    get() {
        if (_ShoppingBag24 != null) {
            return _ShoppingBag24!!
        }
        _ShoppingBag24 = ImageVector.Builder(
            name = "ShoppingBag24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 7f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, 5f, -2.24f)
                arcTo(3f, 3f, 0f, false, true, 17f, 5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(10f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(8.5f)
                curveTo(4f, 7.67f, 4.67f, 7f, 5.5f, 7f)
                horizontalLineTo(7f)
                close()
                moveToRelative(6.63f, 13.5f)
                arcToRelative(3.48f, 3.48f, 0f, false, true, -0.62f, -2f)
                verticalLineToRelative(-10f)
                horizontalLineTo(5.5f)
                verticalLineTo(18f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8f, 20.5f)
                horizontalLineToRelative(5.63f)
                close()
                moveTo(11.5f, 7f)
                verticalLineTo(5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                close()
                moveTo(13f, 7f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.66f, -0.96f)
                curveToRelative(0.1f, 0.3f, 0.16f, 0.63f, 0.16f, 0.96f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(1.51f, 11.5f)
                arcToRelative(2f, 2f, 0f, false, false, 3.99f, 0f)
                verticalLineToRelative(-10f)
                horizontalLineToRelative(-3.99f)
                verticalLineToRelative(10f)
                close()
            }
        }.build()
        return _ShoppingBag24!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBag24: ImageVector? = null
