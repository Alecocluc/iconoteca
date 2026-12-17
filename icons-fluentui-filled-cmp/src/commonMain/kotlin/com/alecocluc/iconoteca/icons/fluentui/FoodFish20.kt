package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FoodFish20: ImageVector
    get() {
        if (_FoodFish20 != null) {
            return _FoodFish20!!
        }
        _FoodFish20 = ImageVector.Builder(
            name = "FoodFish20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.63f, 3.7f)
                curveToRelative(-1.5f, 1.5f, -1.76f, 3.87f, -1.72f, 5.67f)
                arcToRelative(0.4f, 0.4f, 0f, false, true, -0.37f, 0.41f)
                curveToRelative(-1.52f, 0.1f, -3.39f, 0.41f, -4.92f, 1.23f)
                curveToRelative(-0.52f, 0.27f, -0.7f, 0.8f, -0.58f, 1.27f)
                curveToRelative(0.12f, 0.45f, 0.5f, 0.83f, 1.02f, 0.92f)
                curveToRelative(0.7f, 0.14f, 1.5f, 0.3f, 2.18f, 0.52f)
                curveToRelative(0.35f, 0.1f, 0.65f, 0.21f, 0.9f, 0.33f)
                curveToRelative(0.26f, 0.12f, 0.42f, 0.22f, 0.5f, 0.3f)
                curveToRelative(0.09f, 0.09f, 0.2f, 0.25f, 0.31f, 0.5f)
                curveToRelative(0.12f, 0.26f, 0.23f, 0.57f, 0.33f, 0.91f)
                curveToRelative(0.21f, 0.69f, 0.38f, 1.48f, 0.51f, 2.18f)
                curveToRelative(0.1f, 0.52f, 0.47f, 0.9f, 0.93f, 1.02f)
                curveToRelative(0.47f, 0.13f, 1f, -0.06f, 1.27f, -0.57f)
                curveToRelative(0.82f, -1.54f, 1.12f, -3.4f, 1.23f, -4.93f)
                arcToRelative(0.4f, 0.4f, 0f, false, true, 0.4f, -0.37f)
                curveToRelative(1.8f, 0.05f, 4.19f, -0.22f, 5.69f, -1.72f)
                curveToRelative(0.89f, -0.9f, 1.33f, -2.08f, 1.54f, -3.25f)
                curveToRelative(0.2f, -1.17f, 0.17f, -2.37f, 0.08f, -3.32f)
                arcToRelative(3f, 3f, 0f, false, false, -2.73f, -2.73f)
                arcToRelative(12.7f, 12.7f, 0f, false, false, -3.32f, 0.08f)
                curveToRelative(-1.17f, 0.2f, -2.35f, 0.65f, -3.25f, 1.54f)
                close()
                moveToRelative(4.62f, 0.8f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _FoodFish20!!
    }

@Suppress("ObjectPropertyName")
private var _FoodFish20: ImageVector? = null
