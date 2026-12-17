package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShoppingBagCheckmark20: ImageVector
    get() {
        if (_ShoppingBagCheckmark20 != null) {
            return _ShoppingBagCheckmark20!!
        }
        _ShoppingBagCheckmark20 = ImageVector.Builder(
            name = "ShoppingBagCheckmark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -4f, 2f)
                verticalLineTo(6f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(3.26f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -0.66f, -1f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(7f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(3.26f)
                curveToRelative(0.3f, -0.26f, 0.64f, -0.48f, 1f, -0.66f)
                verticalLineTo(7f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2.02f)
                curveToRelative(0.34f, 0.03f, 0.68f, 0.1f, 1f, 0.19f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-1f)
                verticalLineTo(4.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -4f, -2f)
                close()
                moveToRelative(-3f, 2f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                verticalLineTo(6f)
                horizontalLineTo(7f)
                verticalLineTo(4.5f)
                close()
                moveToRelative(3.67f, -1.25f)
                arcTo(1.5f, 1.5f, 0f, false, true, 13f, 4.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(-2f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.45f, -0.12f, -0.88f, -0.33f, -1.25f)
                close()
                moveTo(19f, 14.5f)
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
        return _ShoppingBagCheckmark20!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBagCheckmark20: ImageVector? = null
