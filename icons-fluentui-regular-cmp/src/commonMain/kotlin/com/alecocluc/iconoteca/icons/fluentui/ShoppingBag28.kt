package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShoppingBag28: ImageVector
    get() {
        if (_ShoppingBag28 != null) {
            return _ShoppingBag28!!
        }
        _ShoppingBag28 = ImageVector.Builder(
            name = "ShoppingBag28",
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
                verticalLineTo(22f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(9.5f)
                curveTo(4f, 8.67f, 4.67f, 8f, 5.5f, 8f)
                horizontalLineTo(8f)
                verticalLineTo(5.5f)
                close()
                moveTo(18.5f, 8f)
                verticalLineTo(5.5f)
                arcToRelative(2f, 2f, 0f, false, false, -3.67f, -1.1f)
                curveToRelative(0.1f, 0.35f, 0.17f, 0.72f, 0.17f, 1.1f)
                verticalLineTo(8f)
                horizontalLineToRelative(3.5f)
                close()
                moveToRelative(-5f, -2.5f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineTo(8f)
                horizontalLineToRelative(4f)
                verticalLineTo(5.5f)
                close()
                moveToRelative(2.5f, 4f)
                horizontalLineTo(5.5f)
                verticalLineTo(22f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8f, 24.5f)
                horizontalLineToRelative(8.88f)
                arcTo(3.98f, 3.98f, 0f, false, true, 16f, 22f)
                verticalLineTo(9.5f)
                close()
                moveToRelative(4f, 15f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(-5f)
                verticalLineTo(22f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                close()
            }
        }.build()
        return _ShoppingBag28!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBag28: ImageVector? = null
