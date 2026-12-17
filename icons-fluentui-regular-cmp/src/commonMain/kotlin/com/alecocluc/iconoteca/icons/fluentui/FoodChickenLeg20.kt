package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FoodChickenLeg20: ImageVector
    get() {
        if (_FoodChickenLeg20 != null) {
            return _FoodChickenLeg20!!
        }
        _FoodChickenLeg20 = ImageVector.Builder(
            name = "FoodChickenLeg20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 7f)
                arcToRelative(5f, 5f, 0f, false, false, -9.93f, -0.87f)
                curveToRelative(-0.42f, 1.5f, -0.83f, 2.29f, -1.04f, 2.63f)
                lineToRelative(-1.88f, 1.89f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, 0.85f)
                horizontalLineToRelative(0.39f)
                lineToRelative(-2f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -1.15f, 3.55f)
                curveToRelative(0.08f, 0.06f, 0.15f, 0.13f, 0.2f, 0.21f)
                arcTo(2f, 2f, 0f, false, false, 6.5f, 16.1f)
                lineToRelative(2f, -2f)
                verticalLineToRelative(0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.85f, 0.35f)
                lineToRelative(1.88f, -1.87f)
                curveToRelative(0.34f, -0.21f, 1.15f, -0.63f, 2.7f, -1.07f)
                arcTo(4.97f, 4.97f, 0f, false, false, 18f, 7f)
                close()
                moveToRelative(-9.5f, 5.69f)
                lineToRelative(-2.78f, 2.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.22f, 0.53f)
                arcToRelative(1f, 1f, 0f, false, true, -1.78f, 0.63f)
                curveToRelative(-0.1f, -0.13f, -0.22f, -0.25f, -0.35f, -0.35f)
                arcTo(1f, 1f, 0f, false, true, 4f, 14.5f)
                curveToRelative(0.18f, 0f, 0.37f, -0.06f, 0.51f, -0.21f)
                lineToRelative(2.8f, -2.79f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(1.19f)
                close()
                moveTo(13f, 3f)
                arcToRelative(4f, 4f, 0f, false, true, 1.37f, 7.76f)
                arcToRelative(11.6f, 11.6f, 0f, false, false, -3.8f, 1.47f)
                lineTo(9.49f, 13.3f)
                verticalLineToRelative(-2.23f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, -0.35f)
                lineToRelative(-0.06f, -0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.35f, -0.15f)
                horizontalLineTo(6.71f)
                lineToRelative(1.07f, -1.07f)
                arcToRelative(11.53f, 11.53f, 0f, false, false, 1.28f, -3.1f)
                arcToRelative(3.97f, 3.97f, 0f, false, true, 0.23f, -0.82f)
                arcTo(4f, 4f, 0f, false, true, 13f, 3f)
                close()
            }
        }.build()
        return _FoodChickenLeg20!!
    }

@Suppress("ObjectPropertyName")
private var _FoodChickenLeg20: ImageVector? = null
