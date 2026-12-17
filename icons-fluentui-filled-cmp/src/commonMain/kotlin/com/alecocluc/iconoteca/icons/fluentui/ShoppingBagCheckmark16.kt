package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShoppingBagCheckmark16: ImageVector
    get() {
        if (_ShoppingBagCheckmark16 != null) {
            return _ShoppingBagCheckmark16!!
        }
        _ShoppingBagCheckmark16 = ImageVector.Builder(
            name = "ShoppingBagCheckmark16",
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
                curveToRelative(0.73f, 0f, 1.33f, 0.51f, 1.47f, 1.2f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -2.97f, 0f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.25f, -0.97f)
                arcTo(2f, 2f, 0f, false, true, 9f, 3f)
                verticalLineToRelative(3.6f)
                arcTo(5.5f, 5.5f, 0f, false, false, 7.26f, 15f)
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
                moveToRelative(9f, 9.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.15f, -1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-2.65f, 2.64f)
                lineToRelative(-0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _ShoppingBagCheckmark16!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBagCheckmark16: ImageVector? = null
