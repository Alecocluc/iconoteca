package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShoppingBag24: ImageVector
    get() {
        if (_ShoppingBag24 != null) {
            return _ShoppingBag24!!
        }
        _ShoppingBag24 = ImageVector.Builder(
            name = "ShoppingBag24",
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
                horizontalLineToRelative(6f)
                curveToRelative(-0.62f, -0.74f, -1f, -1.7f, -1f, -2.75f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -0.16f, -0.96f)
                arcTo(1.5f, 1.5f, 0f, false, true, 15.5f, 5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(12.25f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, 5.5f, 0f)
                verticalLineTo(8.5f)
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
            }
        }.build()
        return _ShoppingBag24!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBag24: ImageVector? = null
