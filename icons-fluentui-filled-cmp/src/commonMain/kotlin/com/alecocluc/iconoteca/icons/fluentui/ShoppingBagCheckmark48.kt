package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShoppingBagCheckmark48: ImageVector
    get() {
        if (_ShoppingBagCheckmark48 != null) {
            return _ShoppingBagCheckmark48!!
        }
        _ShoppingBagCheckmark48 = ImageVector.Builder(
            name = "ShoppingBagCheckmark48",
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
                verticalLineToRelative(6.96f)
                arcToRelative(12.94f, 12.94f, 0f, false, false, -10.5f, -0.66f)
                verticalLineTo(14f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-4f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -6.01f, -2.43f)
                curveToRelative(0.33f, 0.74f, 0.51f, 1.56f, 0.51f, 2.43f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(10.04f)
                arcTo(12.99f, 12.99f, 0f, false, false, 24.62f, 44f)
                horizontalLineTo(14.5f)
                arcTo(6.5f, 6.5f, 0f, false, true, 8f, 37.5f)
                verticalLineToRelative(-21f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, -2.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(9.5f, 4f)
                verticalLineToRelative(-4f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -7f, 0f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(7f)
                close()
                moveTo(45f, 35f)
                arcToRelative(11f, 11f, 0f, true, true, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, 22f, 0f)
                close()
                moveToRelative(-4.3f, -4.7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineTo(32f, 37.58f)
                lineToRelative(-3.3f, -3.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(4f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(8f, -8f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                close()
            }
        }.build()
        return _ShoppingBagCheckmark48!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBagCheckmark48: ImageVector? = null
