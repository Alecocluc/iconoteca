package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShoppingBagTag20: ImageVector
    get() {
        if (_ShoppingBagTag20 != null) {
            return _ShoppingBagTag20!!
        }
        _ShoppingBagTag20 = ImageVector.Builder(
            name = "ShoppingBagTag20",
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
                horizontalLineToRelative(4.53f)
                lineToRelative(-0.98f, -1f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(7f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2.05f)
                curveToRelative(0.16f, -0.03f, 0.34f, -0.05f, 0.51f, -0.05f)
                horizontalLineTo(12f)
                verticalLineTo(7f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2.08f)
                curveToRelative(0.37f, 0.09f, 0.7f, 0.27f, 1f, 0.51f)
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
                moveToRelative(-0.24f, 12.2f)
                arcToRelative(1.51f, 1.51f, 0f, false, true, -0.43f, -1.06f)
                verticalLineToRelative(-2.88f)
                curveToRelative(0f, -0.83f, 0.68f, -1.51f, 1.51f, -1.51f)
                horizontalLineToRelative(2.87f)
                curveToRelative(0.4f, 0f, 0.8f, 0.16f, 1.07f, 0.45f)
                lineToRelative(3.11f, 3.14f)
                curveToRelative(0.6f, 0.6f, 0.58f, 1.57f, -0.02f, 2.15f)
                lineToRelative(-2.95f, 2.84f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, -0.03f)
                lineToRelative(-3.04f, -3.1f)
                close()
                moveToRelative(1.57f, -2.7f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                close()
            }
        }.build()
        return _ShoppingBagTag20!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBagTag20: ImageVector? = null
