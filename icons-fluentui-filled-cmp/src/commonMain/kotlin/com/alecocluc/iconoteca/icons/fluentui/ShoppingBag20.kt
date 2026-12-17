package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShoppingBag20: ImageVector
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
                moveTo(6f, 4.5f)
                verticalLineTo(6f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(8f)
                arcToRelative(2.93f, 2.93f, 0f, false, false, 0.88f, 2.13f)
                arcTo(3f, 3f, 0f, false, false, 7f, 18f)
                horizontalLineToRelative(4.76f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, -0.76f, -2f)
                verticalLineTo(4.5f)
                arcToRelative(2.48f, 2.48f, 0f, false, false, -0.33f, -1.24f)
                arcToRelative(1.48f, 1.48f, 0f, false, true, 2.21f, 0.66f)
                curveToRelative(0.08f, 0.18f, 0.12f, 0.37f, 0.12f, 0.58f)
                verticalLineTo(6f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-1f)
                verticalLineTo(4.5f)
                arcToRelative(2.48f, 2.48f, 0f, false, false, -4f, -2f)
                arcTo(2.54f, 2.54f, 0f, false, false, 8.5f, 2f)
                arcToRelative(2.42f, 2.42f, 0f, false, false, -1.77f, 0.73f)
                arcTo(2.43f, 2.43f, 0f, false, false, 6f, 4.5f)
                close()
                moveToRelative(1f, 0f)
                arcToRelative(1.48f, 1.48f, 0f, false, true, 0.91f, -1.38f)
                arcToRelative(1.48f, 1.48f, 0f, false, true, 1.97f, 0.8f)
                curveToRelative(0.08f, 0.18f, 0.12f, 0.37f, 0.12f, 0.58f)
                verticalLineTo(6f)
                horizontalLineTo(7f)
                verticalLineTo(4.5f)
                close()
            }
        }.build()
        return _ShoppingBag20!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBag20: ImageVector? = null
