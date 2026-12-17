package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShoppingBagAdd20: ImageVector
    get() {
        if (_ShoppingBagAdd20 != null) {
            return _ShoppingBagAdd20!!
        }
        _ShoppingBagAdd20 = ImageVector.Builder(
            name = "ShoppingBagAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 19f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(0f, -7f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(14f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(15f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(14f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(6f, 6f)
                verticalLineTo(4.5f)
                arcToRelative(2.42f, 2.42f, 0f, false, true, 0.73f, -1.77f)
                arcTo(2.43f, 2.43f, 0f, false, true, 8.5f, 2f)
                arcToRelative(2.43f, 2.43f, 0f, false, true, 1.5f, 0.5f)
                arcToRelative(2.44f, 2.44f, 0f, false, true, 2.48f, -0.3f)
                arcToRelative(2.53f, 2.53f, 0f, false, true, 1.32f, 1.33f)
                curveToRelative(0.13f, 0.3f, 0.2f, 0.63f, 0.2f, 0.97f)
                verticalLineTo(6f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2.2f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -4f, 0.4f)
                verticalLineTo(6f)
                horizontalLineToRelative(1f)
                verticalLineTo(4.5f)
                arcToRelative(1.47f, 1.47f, 0f, false, false, -0.44f, -1.06f)
                arcTo(1.48f, 1.48f, 0f, false, false, 11.5f, 3f)
                curveToRelative(-0.3f, 0f, -0.58f, 0.09f, -0.83f, 0.26f)
                arcTo(2.5f, 2.5f, 0f, false, true, 11f, 4.5f)
                verticalLineToRelative(5.76f)
                arcToRelative(5.49f, 5.49f, 0f, false, false, -0.74f, 7.74f)
                horizontalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(4f, 0f)
                verticalLineTo(4.5f)
                arcToRelative(1.47f, 1.47f, 0f, false, false, -0.44f, -1.06f)
                arcTo(1.48f, 1.48f, 0f, false, false, 8.5f, 3f)
                arcToRelative(1.47f, 1.47f, 0f, false, false, -1.06f, 0.44f)
                arcTo(1.48f, 1.48f, 0f, false, false, 7f, 4.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(3f)
                close()
            }
        }.build()
        return _ShoppingBagAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBagAdd20: ImageVector? = null
