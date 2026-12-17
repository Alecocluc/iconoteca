package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShoppingBagDismiss24: ImageVector
    get() {
        if (_ShoppingBagDismiss24 != null) {
            return _ShoppingBagDismiss24!!
        }
        _ShoppingBagDismiss24 = ImageVector.Builder(
            name = "ShoppingBagDismiss24",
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
                curveToRelative(-0.47f, -0.2f, -0.98f, -0.34f, -1.5f, -0.42f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(-3.99f)
                verticalLineToRelative(3.23f)
                curveToRelative(-0.55f, 0.28f, -1.06f, 0.65f, -1.5f, 1.07f)
                verticalLineTo(8.5f)
                horizontalLineTo(5.5f)
                verticalLineTo(18f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8f, 20.5f)
                horizontalLineToRelative(3.73f)
                curveToRelative(0.29f, 0.55f, 0.65f, 1.06f, 1.08f, 1.5f)
                horizontalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(8.5f)
                curveTo(4f, 7.67f, 4.67f, 7f, 5.5f, 7f)
                horizontalLineTo(7f)
                close()
                moveToRelative(4.5f, 0f)
                verticalLineTo(5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                close()
                moveTo(13f, 7f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.66f, -0.96f)
                curveToRelative(0.1f, 0.3f, 0.16f, 0.63f, 0.16f, 0.96f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(10f, 10.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-7.15f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.64f, 1.65f)
                lineToRelative(-1.64f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.65f, -1.64f)
                lineToRelative(1.65f, 1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.64f, -1.65f)
                lineToRelative(1.64f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.65f, 1.64f)
                lineToRelative(-1.65f, -1.64f)
                close()
            }
        }.build()
        return _ShoppingBagDismiss24!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBagDismiss24: ImageVector? = null
