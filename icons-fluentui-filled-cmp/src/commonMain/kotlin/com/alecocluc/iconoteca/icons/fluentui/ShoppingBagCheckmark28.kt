package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShoppingBagCheckmark28: ImageVector
    get() {
        if (_ShoppingBagCheckmark28 != null) {
            return _ShoppingBagCheckmark28!!
        }
        _ShoppingBagCheckmark28 = ImageVector.Builder(
            name = "ShoppingBagCheckmark28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 5.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 6f, -2.45f)
                arcToRelative(3.49f, 3.49f, 0f, false, true, 6f, 2.45f)
                verticalLineTo(8f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(4.37f)
                arcToRelative(7.47f, 7.47f, 0f, false, false, -6.5f, -0.25f)
                verticalLineTo(8f)
                horizontalLineToRelative(1f)
                verticalLineTo(5.5f)
                arcToRelative(2f, 2f, 0f, false, false, -3.67f, -1.1f)
                curveToRelative(0.1f, 0.35f, 0.17f, 0.72f, 0.17f, 1.1f)
                verticalLineTo(8f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(6.5f)
                arcToRelative(7.49f, 7.49f, 0f, false, false, -0.6f, 11.5f)
                horizontalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(9.5f)
                curveTo(4f, 8.67f, 4.67f, 8f, 5.5f, 8f)
                horizontalLineTo(8f)
                verticalLineTo(5.5f)
                close()
                moveToRelative(5.5f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineTo(8f)
                horizontalLineToRelative(4f)
                verticalLineTo(5.5f)
                close()
                moveToRelative(13.5f, 15f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-2.65f, -2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(19f, 22.29f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(5f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _ShoppingBagCheckmark28!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBagCheckmark28: ImageVector? = null
