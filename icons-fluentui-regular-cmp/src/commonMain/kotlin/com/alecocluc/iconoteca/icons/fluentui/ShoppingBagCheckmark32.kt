package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShoppingBagCheckmark32: ImageVector
    get() {
        if (_ShoppingBagCheckmark32 != null) {
            return _ShoppingBagCheckmark32!!
        }
        _ShoppingBagCheckmark32 = ImageVector.Builder(
            name = "ShoppingBagCheckmark32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 2f)
                arcTo(4.5f, 4.5f, 0f, false, false, 9f, 6.5f)
                verticalLineTo(10f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(13.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 9.5f, 30f)
                horizontalLineToRelative(7.84f)
                arcToRelative(9.05f, 9.05f, 0f, false, true, -1.82f, -2f)
                horizontalLineTo(9.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7f, 25.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(3.52f)
                arcToRelative(8.97f, 8.97f, 0f, false, true, 2f, -1f)
                verticalLineTo(12f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2.22f)
                curveToRelative(0.7f, 0.16f, 1.37f, 0.4f, 2f, 0.72f)
                verticalLineTo(12f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-2f)
                verticalLineTo(6.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -7f, -3.74f)
                arcTo(4.48f, 4.48f, 0f, false, false, 13.5f, 2f)
                close()
                moveToRelative(7.5f, 8f)
                horizontalLineToRelative(-3f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.82f, -0.22f, -1.59f, -0.6f, -2.25f)
                arcTo(2.5f, 2.5f, 0f, false, true, 21f, 6.5f)
                verticalLineTo(10f)
                close()
                moveTo(11f, 6.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineTo(10f)
                horizontalLineToRelative(-5f)
                verticalLineTo(6.5f)
                close()
                moveToRelative(12f, 9f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                close()
                moveToRelative(4.53f, 4.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-4.72f, 4.72f)
                lineToRelative(-1.97f, -1.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(5.25f, -5.25f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                close()
            }
        }.build()
        return _ShoppingBagCheckmark32!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBagCheckmark32: ImageVector? = null
