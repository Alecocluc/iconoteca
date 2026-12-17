package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FoodFish24: ImageVector
    get() {
        if (_FoodFish24 != null) {
            return _FoodFish24!!
        }
        _FoodFish24 = ImageVector.Builder(
            name = "FoodFish24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.36f, 4.1f)
                curveToRelative(-1f, 1f, -1.58f, 2.34f, -1.91f, 3.68f)
                arcTo(16.66f, 16.66f, 0f, false, false, 8f, 11.73f)
                curveToRelative(0f, 0.17f, -0.14f, 0.32f, -0.32f, 0.32f)
                curveToRelative(-1.77f, 0f, -4.01f, 0.22f, -5.83f, 1.09f)
                curveToRelative(-0.68f, 0.32f, -0.97f, 1f, -0.82f, 1.63f)
                curveToRelative(0.13f, 0.6f, 0.61f, 1.09f, 1.26f, 1.25f)
                curveToRelative(0.8f, 0.19f, 1.72f, 0.44f, 2.52f, 0.72f)
                curveToRelative(0.4f, 0.15f, 0.76f, 0.3f, 1.05f, 0.44f)
                curveToRelative(0.3f, 0.15f, 0.49f, 0.28f, 0.58f, 0.37f)
                curveToRelative(0.1f, 0.1f, 0.22f, 0.28f, 0.37f, 0.58f)
                curveToRelative(0.15f, 0.29f, 0.3f, 0.65f, 0.44f, 1.05f)
                curveToRelative(0.28f, 0.8f, 0.53f, 1.72f, 0.72f, 2.52f)
                curveToRelative(0.16f, 0.65f, 0.65f, 1.13f, 1.25f, 1.26f)
                curveToRelative(0.64f, 0.14f, 1.3f, -0.14f, 1.63f, -0.82f)
                curveToRelative(0.87f, -1.82f, 1.08f, -4.06f, 1.1f, -5.82f)
                curveToRelative(0f, -0.18f, 0.14f, -0.33f, 0.32f, -0.33f)
                curveToRelative(1.2f, 0f, 2.6f, -0.1f, 3.95f, -0.43f)
                arcToRelative(7.78f, 7.78f, 0f, false, false, 3.67f, -1.91f)
                arcToRelative(7.4f, 7.4f, 0f, false, false, 1.92f, -4.06f)
                curveToRelative(0.25f, -1.45f, 0.2f, -2.92f, 0.1f, -4.09f)
                arcToRelative(3.77f, 3.77f, 0f, false, false, -3.41f, -3.4f)
                arcToRelative(15.68f, 15.68f, 0f, false, false, -4.1f, 0.09f)
                arcToRelative(7.4f, 7.4f, 0f, false, false, -4.05f, 1.91f)
                close()
                moveTo(16f, 5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
            }
        }.build()
        return _FoodFish24!!
    }

@Suppress("ObjectPropertyName")
private var _FoodFish24: ImageVector? = null
