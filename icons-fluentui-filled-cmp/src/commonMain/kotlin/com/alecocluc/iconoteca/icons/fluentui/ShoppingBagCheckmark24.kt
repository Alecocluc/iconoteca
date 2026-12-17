package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShoppingBagCheckmark24: ImageVector
    get() {
        if (_ShoppingBagCheckmark24 != null) {
            return _ShoppingBagCheckmark24!!
        }
        _ShoppingBagCheckmark24 = ImageVector.Builder(
            name = "ShoppingBagCheckmark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 5f)
                verticalLineToRelative(2f)
                horizontalLineTo(5.5f)
                curveTo(4.67f, 7f, 4f, 7.67f, 4f, 8.5f)
                verticalLineTo(18f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(4.81f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, 0.19f, -9.19f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -0.16f, -0.96f)
                arcTo(1.5f, 1.5f, 0f, false, true, 15.5f, 5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(4.73f)
                arcToRelative(6.47f, 6.47f, 0f, false, true, 5.5f, -0.23f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(17f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -5f, -2.24f)
                arcTo(3f, 3f, 0f, false, false, 7f, 5f)
                close()
                moveToRelative(1.5f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-3f)
                verticalLineTo(5f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-2.15f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-3.65f, 3.64f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _ShoppingBagCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBagCheckmark24: ImageVector? = null
