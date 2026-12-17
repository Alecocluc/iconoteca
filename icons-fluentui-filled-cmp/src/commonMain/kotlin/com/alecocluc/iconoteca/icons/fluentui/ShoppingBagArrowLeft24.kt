package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShoppingBagArrowLeft24: ImageVector
    get() {
        if (_ShoppingBagArrowLeft24 != null) {
            return _ShoppingBagArrowLeft24!!
        }
        _ShoppingBagArrowLeft24 = ImageVector.Builder(
            name = "ShoppingBagArrowLeft24",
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
                verticalLineToRelative(3f)
                arcToRelative(6.48f, 6.48f, 0f, false, false, -5.5f, 0.23f)
                verticalLineTo(7f)
                horizontalLineToRelative(1f)
                verticalLineTo(5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.66f, -0.96f)
                curveToRelative(0.1f, 0.3f, 0.16f, 0.63f, 0.16f, 0.96f)
                verticalLineToRelative(7.81f)
                arcToRelative(6.48f, 6.48f, 0f, false, false, -0.19f, 9.19f)
                horizontalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(8.5f)
                curveTo(4f, 7.67f, 4.67f, 7f, 5.5f, 7f)
                horizontalLineTo(7f)
                close()
                moveToRelative(4.5f, -2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                verticalLineTo(5f)
                close()
                moveToRelative(6f, 7f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(-0.78f, 2.59f)
                lineToRelative(-0.07f, 0.06f)
                lineToRelative(-2.52f, 2.51f)
                lineToRelative(-0.04f, 0.05f)
                lineToRelative(-0.04f, 0.08f)
                lineToRelative(-0.02f, 0.06f)
                lineToRelative(-0.02f, 0.08f)
                verticalLineToRelative(0.11f)
                lineToRelative(0.01f, 0.09f)
                lineToRelative(0.03f, 0.08f)
                lineToRelative(0.03f, 0.06f)
                lineToRelative(0.05f, 0.07f)
                lineToRelative(2.52f, 2.51f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.76f, -0.63f)
                lineToRelative(-0.05f, -0.07f)
                lineTo(15.7f, 18f)
                horizontalLineToRelative(4.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.41f)
                verticalLineToRelative(-0.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.41f, -0.5f)
                horizontalLineToRelative(-4.88f)
                lineToRelative(1.65f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.05f, -0.63f)
                lineToRelative(-0.05f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.64f, -0.06f)
                close()
            }
        }.build()
        return _ShoppingBagArrowLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBagArrowLeft24: ImageVector? = null
