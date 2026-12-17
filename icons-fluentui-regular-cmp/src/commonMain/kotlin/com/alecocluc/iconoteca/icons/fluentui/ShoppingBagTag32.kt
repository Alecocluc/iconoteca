package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShoppingBagTag32: ImageVector
    get() {
        if (_ShoppingBagTag32 != null) {
            return _ShoppingBagTag32!!
        }
        _ShoppingBagTag32 = ImageVector.Builder(
            name = "ShoppingBagTag32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 2f)
                arcTo(4.5f, 4.5f, 0f, false, false, 9f, 6.5f)
                verticalLineTo(10f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(13.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 9.5f, 30f)
                horizontalLineToRelative(10.88f)
                lineToRelative(-2f, -2f)
                horizontalLineTo(9.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7f, 25.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(2f)
                verticalLineTo(12f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(3.39f)
                lineToRelative(0.14f, 0.13f)
                lineTo(27f, 17.39f)
                verticalLineTo(12f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-2f)
                verticalLineTo(6.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -7f, -3.74f)
                arcTo(4.48f, 4.48f, 0f, false, false, 13.5f, 2f)
                close()
                moveToRelative(7.5f, 8f)
                horizontalLineToRelative(-3f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.82f, -0.22f, -1.59f, -0.6f, -2.25f)
                arcTo(2.5f, 2.5f, 0f, false, true, 21f, 6.5f)
                verticalLineTo(10f)
                close()
                moveTo(11f, 6.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineTo(10f)
                horizontalLineToRelative(-5f)
                verticalLineTo(6.5f)
                close()
                moveToRelative(18.8f, 15.8f)
                arcToRelative(2.4f, 2.4f, 0f, false, true, 0f, 3.4f)
                lineToRelative(-4.1f, 4.1f)
                arcToRelative(2.4f, 2.4f, 0f, false, true, -3.4f, 0f)
                lineToRelative(-5.71f, -5.72f)
                arcToRelative(2f, 2f, 0f, false, true, -0.59f, -1.41f)
                verticalLineTo(18f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(4.67f)
                arcToRelative(2f, 2f, 0f, false, true, 1.41f, 0.59f)
                lineToRelative(5.72f, 5.71f)
                close()
                moveToRelative(-11.3f, -2.8f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                close()
            }
        }.build()
        return _ShoppingBagTag32!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBagTag32: ImageVector? = null
