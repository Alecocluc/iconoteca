package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FoodChickenLeg20: ImageVector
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
                moveTo(7.3f, 11.5f)
                horizontalLineToRelative(1.2f)
                verticalLineToRelative(1.19f)
                lineToRelative(-2.78f, 2.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.22f, 0.53f)
                arcToRelative(1f, 1f, 0f, false, true, -1.78f, 0.63f)
                curveToRelative(-0.1f, -0.13f, -0.22f, -0.25f, -0.35f, -0.35f)
                arcTo(1f, 1f, 0f, false, true, 4f, 14.5f)
                curveToRelative(0.18f, 0f, 0.37f, -0.06f, 0.51f, -0.21f)
                lineToRelative(2.8f, -2.79f)
                close()
            }
        }.build()
        return _FoodChickenLeg20!!
    }

@Suppress("ObjectPropertyName")
private var _FoodChickenLeg20: ImageVector? = null
