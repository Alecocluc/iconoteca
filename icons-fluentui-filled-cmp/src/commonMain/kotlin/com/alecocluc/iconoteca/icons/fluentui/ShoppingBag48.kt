package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShoppingBag48: ImageVector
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
                moveTo(14f, 10f)
                arcToRelative(6f, 6f, 0f, false, true, 10f, -4.47f)
                arcTo(6f, 6f, 0f, false, true, 34f, 10f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(22.25f)
                arcToRelative(5.25f, 5.25f, 0f, true, true, -10.5f, 0f)
                verticalLineTo(14f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-4f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -6.01f, -2.43f)
                curveToRelative(0.33f, 0.74f, 0.51f, 1.56f, 0.51f, 2.43f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(24.75f)
                curveToRelative(0f, 2.03f, 0.78f, 3.87f, 2.05f, 5.25f)
                horizontalLineTo(14.5f)
                arcTo(6.5f, 6.5f, 0f, false, true, 8f, 37.5f)
                verticalLineToRelative(-21f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, -2.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(2.5f, 4f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-4f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -7f, 0f)
                verticalLineToRelative(4f)
                close()
            }
        }.build()
        return _ShoppingBag48!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBag48: ImageVector? = null
