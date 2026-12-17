package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShoppingBag32: ImageVector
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
                moveTo(9f, 6.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 7f, -3.74f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 7f, 3.74f)
                verticalLineTo(10f)
                horizontalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(14.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                verticalLineTo(10f)
                horizontalLineToRelative(1f)
                verticalLineTo(6.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.6f, -2.25f)
                curveToRelative(0.38f, 0.66f, 0.6f, 1.43f, 0.6f, 2.25f)
                verticalLineToRelative(20f)
                curveToRelative(0f, 1.33f, 0.47f, 2.55f, 1.26f, 3.5f)
                horizontalLineTo(9.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 5f, 25.5f)
                verticalLineTo(12f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(2f)
                verticalLineTo(6.5f)
                close()
                moveToRelative(2f, 3.5f)
                horizontalLineToRelative(5f)
                verticalLineTo(6.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                verticalLineTo(10f)
                close()
            }
        }.build()
        return _ShoppingBag32!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBag32: ImageVector? = null
