package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShoppingBagTag16: ImageVector
    get() {
        if (_ShoppingBagTag16 != null) {
            return _ShoppingBagTag16!!
        }
        _ShoppingBagTag16 = ImageVector.Builder(
            name = "ShoppingBagTag16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-0.5f)
                curveTo(2.67f, 5f, 2f, 5.67f, 2f, 6.5f)
                verticalLineTo(13f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4.53f)
                lineToRelative(-0.98f, -1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(7.88f)
                curveToRelative(0.19f, 0f, 0.38f, 0.02f, 0.55f, 0.06f)
                arcTo(1.5f, 1.5f, 0f, false, false, 10.5f, 5f)
                horizontalLineTo(10f)
                verticalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, false, -3f, -1.73f)
                arcTo(2f, 2f, 0f, false, false, 4f, 3f)
                close()
                moveToRelative(1f, 2f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(2f)
                horizontalLineTo(5f)
                close()
                moveToRelative(3f, 0f)
                verticalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, false, -0.25f, -0.97f)
                arcTo(1f, 1f, 0f, false, true, 9f, 3f)
                verticalLineToRelative(2f)
                horizontalLineTo(8f)
                close()
                moveToRelative(-0.57f, 7.45f)
                arcTo(1.51f, 1.51f, 0f, false, true, 7f, 11.39f)
                verticalLineTo(8.51f)
                curveTo(7f, 7.68f, 7.68f, 7f, 8.51f, 7f)
                horizontalLineToRelative(2.87f)
                curveToRelative(0.4f, 0f, 0.8f, 0.16f, 1.07f, 0.45f)
                lineToRelative(3.11f, 3.14f)
                curveToRelative(0.6f, 0.6f, 0.58f, 1.57f, -0.02f, 2.15f)
                lineToRelative(-2.95f, 2.84f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, -0.03f)
                lineToRelative(-3.04f, -3.1f)
                close()
                moveTo(9f, 9.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                close()
            }
        }.build()
        return _ShoppingBagTag16!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBagTag16: ImageVector? = null
