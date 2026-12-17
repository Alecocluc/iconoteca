package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShoppingBagCheckmark48: ImageVector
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
                moveTo(20f, 4f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8f, 16.5f)
                verticalLineToRelative(21f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 6.5f, 6.5f)
                horizontalLineToRelative(10.12f)
                curveToRelative(-0.72f, -0.75f, -1.36f, -1.6f, -1.88f, -2.5f)
                horizontalLineTo(14.5f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineToRelative(-21f)
                horizontalLineTo(27f)
                verticalLineToRelative(7.54f)
                curveToRelative(0.78f, -0.5f, 1.62f, -0.91f, 2.5f, -1.24f)
                verticalLineToRelative(-6.3f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(5.98f)
                curveToRelative(0.87f, 0.24f, 1.71f, 0.57f, 2.5f, 0.98f)
                verticalLineTo(16.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineTo(34f)
                verticalLineToRelative(-4f)
                arcToRelative(6f, 6f, 0f, false, false, -10f, -4.47f)
                arcTo(5.98f, 5.98f, 0f, false, false, 20f, 4f)
                close()
                moveToRelative(11.5f, 10f)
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
