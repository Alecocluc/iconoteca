package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShoppingBagTag16: ImageVector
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
                moveTo(4f, 5f)
                verticalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, 3f, -1.73f)
                arcTo(2f, 2f, 0f, false, true, 10f, 3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.68f, 0f, 1.25f, 0.45f, 1.43f, 1.06f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.55f, -0.06f)
                horizontalLineTo(9f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.25f, -0.97f)
                arcTo(2f, 2f, 0f, false, true, 8f, 3f)
                verticalLineToRelative(3.05f)
                curveTo(6.86f, 6.3f, 6f, 7.3f, 6f, 8.51f)
                verticalLineToRelative(2.88f)
                curveToRelative(0f, 0.66f, 0.26f, 1.29f, 0.72f, 1.76f)
                lineToRelative(1.7f, 1.74f)
                lineToRelative(0.08f, 0.11f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6.5f)
                curveTo(2f, 5.67f, 2.67f, 5f, 3.5f, 5f)
                horizontalLineTo(4f)
                close()
                moveToRelative(2f, -3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
                moveToRelative(1.43f, 10.45f)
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
