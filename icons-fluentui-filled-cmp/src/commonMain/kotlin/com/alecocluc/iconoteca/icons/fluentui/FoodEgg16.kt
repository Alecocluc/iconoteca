package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FoodEgg16: ImageVector
    get() {
        if (_FoodEgg16 != null) {
            return _FoodEgg16!!
        }
        _FoodEgg16 = ImageVector.Builder(
            name = "FoodEgg16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.7f, 8.22f)
                arcToRelative(0.73f, 0.73f, 0f, false, true, 0.2f, -0.37f)
                arcToRelative(0.38f, 0.38f, 0f, false, true, 0.11f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.19f, -0.99f)
                curveToRelative(-0.4f, -0.08f, -0.76f, 0.13f, -0.98f, 0.33f)
                curveToRelative(-0.24f, 0.23f, -0.43f, 0.54f, -0.5f, 0.9f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.97f, 0.2f)
                close()
                moveTo(3.51f, 5.83f)
                curveToRelative(-1.79f, 1.42f, -1.83f, 3.84f, -1f, 5.46f)
                arcToRelative(3.61f, 3.61f, 0f, false, false, 3.28f, 2.07f)
                lineToRelative(0.92f, -0.02f)
                curveToRelative(0.69f, -0.03f, 0.82f, -0.04f, 1.78f, 0.35f)
                curveToRelative(1.28f, 0.52f, 2.65f, 0.37f, 3.79f, -0.35f)
                curveToRelative(1.03f, -0.65f, 1.62f, -2.15f, 1.52f, -3.37f)
                curveToRelative(-0.06f, -0.65f, 0f, -0.91f, 0.07f, -1.21f)
                curveToRelative(0.05f, -0.27f, 0.12f, -0.56f, 0.12f, -1.18f)
                curveToRelative(0f, -1.32f, -0.39f, -2.16f, -0.78f, -2.84f)
                arcToRelative(5.32f, 5.32f, 0f, false, false, -2.01f, -2.13f)
                arcToRelative(4.54f, 4.54f, 0f, false, false, -4.33f, -0.11f)
                arcTo(5.31f, 5.31f, 0f, false, false, 4.6f, 4.74f)
                curveToRelative(-0.24f, 0.41f, -0.48f, 0.61f, -1.08f, 1.09f)
                close()
                moveTo(11.6f, 8.3f)
                arcToRelative(3.3f, 3.3f, 0f, true, true, -6.6f, 0f)
                arcToRelative(3.3f, 3.3f, 0f, false, true, 6.6f, 0f)
                close()
            }
        }.build()
        return _FoodEgg16!!
    }

@Suppress("ObjectPropertyName")
private var _FoodEgg16: ImageVector? = null
