package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShoppingBagCheckmark32: ImageVector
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
                moveTo(9f, 6.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 7f, -3.74f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 7f, 3.74f)
                verticalLineTo(10f)
                horizontalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(2.94f)
                arcToRelative(8.96f, 8.96f, 0f, false, false, -7f, -0.43f)
                verticalLineTo(10f)
                horizontalLineToRelative(1f)
                verticalLineTo(6.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.6f, -2.25f)
                curveToRelative(0.38f, 0.66f, 0.6f, 1.43f, 0.6f, 2.25f)
                verticalLineToRelative(9.02f)
                arcTo(9f, 9f, 0f, false, false, 17.34f, 30f)
                horizontalLineTo(9.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 5f, 25.5f)
                verticalLineTo(12f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(2f)
                verticalLineTo(6.5f)
                close()
                moveToRelative(7f, 3.5f)
                verticalLineTo(6.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                verticalLineTo(10f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(7f, 5.5f)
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
