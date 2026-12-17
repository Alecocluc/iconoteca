package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShoppingBag20: ImageVector
    get() {
        if (_ShoppingBag20 != null) {
            return _ShoppingBag20!!
        }
        _ShoppingBag20 = ImageVector.Builder(
            name = "ShoppingBag20",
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
                horizontalLineToRelative(6.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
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
                moveTo(7f, 17f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(7f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.56f, 0.19f, 1.08f, 0.5f, 1.5f)
                horizontalLineTo(7f)
                close()
                moveToRelative(8f, -1.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(8.5f)
                close()
            }
        }.build()
        return _ShoppingBag20!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBag20: ImageVector? = null
