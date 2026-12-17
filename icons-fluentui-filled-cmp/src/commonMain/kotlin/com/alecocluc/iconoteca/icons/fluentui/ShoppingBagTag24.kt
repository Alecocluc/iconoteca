package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShoppingBagTag24: ImageVector
    get() {
        if (_ShoppingBagTag24 != null) {
            return _ShoppingBagTag24!!
        }
        _ShoppingBagTag24 = ImageVector.Builder(
            name = "ShoppingBagTag24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 7f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, 5f, -2.24f)
                arcTo(3f, 3f, 0f, false, true, 17f, 5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(4.32f)
                lineToRelative(-0.97f, -0.96f)
                arcToRelative(3f, 3f, 0f, false, false, -2.11f, -0.86f)
                horizontalLineTo(14.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(1f)
                verticalLineTo(5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.66f, -0.96f)
                curveToRelative(0.1f, 0.3f, 0.16f, 0.63f, 0.16f, 0.96f)
                verticalLineToRelative(6.17f)
                arcTo(3f, 3f, 0f, false, false, 11f, 14f)
                verticalLineToRelative(2.93f)
                arcToRelative(3f, 3f, 0f, false, false, 0.86f, 2.1f)
                lineTo(14.77f, 22f)
                horizontalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(8.5f)
                curveTo(4f, 7.67f, 4.67f, 7f, 5.5f, 7f)
                horizontalLineTo(7f)
                close()
                moveToRelative(1.5f, -2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                verticalLineTo(5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                close()
                moveToRelative(4.07f, 13.33f)
                lineToRelative(4f, 4.07f)
                arcToRelative(2f, 2f, 0f, false, false, 2.86f, 0.02f)
                lineToRelative(2.99f, -3f)
                arcToRelative(2f, 2f, 0f, false, false, -0.01f, -2.83f)
                lineToRelative(-4.08f, -4.01f)
                arcToRelative(2f, 2f, 0f, false, false, -1.41f, -0.58f)
                horizontalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(2.93f)
                arcToRelative(2f, 2f, 0f, false, false, 0.57f, 1.4f)
                close()
                moveTo(16f, 15f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
        }.build()
        return _ShoppingBagTag24!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBagTag24: ImageVector? = null
