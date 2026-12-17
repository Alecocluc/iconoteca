package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FoodChickenLeg32: ImageVector
    get() {
        if (_FoodChickenLeg32 != null) {
            return _FoodChickenLeg32!!
        }
        _FoodChickenLeg32 = ImageVector.Builder(
            name = "FoodChickenLeg32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(30f, 10.5f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, -16.86f, -1.53f)
                arcToRelative(21.28f, 21.28f, 0f, false, true, -1.86f, 4.34f)
                lineToRelative(-3.99f, 3.98f)
                arcTo(1f, 1f, 0f, false, false, 8f, 19f)
                horizontalLineToRelative(0.1f)
                lineToRelative(-3.02f, 3.02f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -1.71f, 6.26f)
                curveToRelative(0.13f, 0.1f, 0.26f, 0.22f, 0.36f, 0.36f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 6.25f, -1.74f)
                lineTo(13f, 23.88f)
                verticalLineTo(24f)
                arcToRelative(1f, 1f, 0f, false, false, 1.7f, 0.7f)
                lineToRelative(4f, -3.98f)
                curveToRelative(0.65f, -0.4f, 1.99f, -1.09f, 4.37f, -1.86f)
                arcTo(8.5f, 8.5f, 0f, false, false, 30f, 10.5f)
                close()
                moveTo(13f, 21.05f)
                lineToRelative(-4.68f, 4.68f)
                curveToRelative(-0.21f, 0.21f, -0.32f, 0.49f, -0.32f, 0.77f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.69f, 0.92f)
                arcToRelative(3.98f, 3.98f, 0f, false, false, -0.73f, -0.73f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5.5f, 24f)
                curveToRelative(0.28f, 0f, 0.55f, -0.11f, 0.75f, -0.31f)
                lineTo(10.94f, 19f)
                horizontalLineTo(13f)
                verticalLineToRelative(2.05f)
                close()
                moveTo(21.5f, 4f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 1.01f, 12.93f)
                curveToRelative(-2.67f, 0.87f, -4.19f, 1.67f, -4.97f, 2.15f)
                arcToRelative(1f, 1f, 0f, false, false, -0.18f, 0.14f)
                lineTo(15f, 21.6f)
                verticalLineTo(18f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-3.59f)
                lineToRelative(2.36f, -2.36f)
                arcToRelative(1f, 1f, 0f, false, false, 0.14f, -0.18f)
                arcToRelative(22.68f, 22.68f, 0f, false, false, 2.19f, -5.08f)
                arcTo(6.5f, 6.5f, 0f, false, true, 21.5f, 4f)
                close()
            }
        }.build()
        return _FoodChickenLeg32!!
    }

@Suppress("ObjectPropertyName")
private var _FoodChickenLeg32: ImageVector? = null
