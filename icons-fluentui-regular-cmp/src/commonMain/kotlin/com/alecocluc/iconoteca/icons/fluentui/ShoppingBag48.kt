package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShoppingBag48: ImageVector
    get() {
        if (_ShoppingBag48 != null) {
            return _ShoppingBag48!!
        }
        _ShoppingBag48 = ImageVector.Builder(
            name = "ShoppingBag48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 4f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8f, 16.5f)
                verticalLineToRelative(21f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 6.5f, 6.5f)
                horizontalLineToRelative(19f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 6.5f, -6.5f)
                verticalLineToRelative(-21f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineTo(34f)
                verticalLineToRelative(-4f)
                arcToRelative(6f, 6f, 0f, false, false, -10f, -4.47f)
                arcTo(5.98f, 5.98f, 0f, false, false, 20f, 4f)
                close()
                moveToRelative(17.5f, 12.5f)
                verticalLineToRelative(21f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineToRelative(-21f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(-9.12f, 25f)
                horizontalLineTo(14.5f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineToRelative(-21f)
                horizontalLineTo(27f)
                verticalLineToRelative(21f)
                curveToRelative(0f, 1.5f, 0.51f, 2.9f, 1.38f, 4f)
                close()
                moveTo(31.5f, 14f)
                horizontalLineTo(26f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.87f, -0.18f, -1.69f, -0.51f, -2.43f)
                arcTo(3.49f, 3.49f, 0f, false, true, 31.5f, 10f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(-8f, -4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(-4f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                close()
            }
        }.build()
        return _ShoppingBag48!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBag48: ImageVector? = null
