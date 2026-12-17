package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FoodEgg20: ImageVector
    get() {
        if (_FoodEgg20 != null) {
            return _FoodEgg20!!
        }
        _FoodEgg20 = ImageVector.Builder(
            name = "FoodEgg20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.47f, 9.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.14f, -0.98f)
                arcToRelative(2.14f, 2.14f, 0f, false, false, -2.35f, 2.16f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                curveToRelative(0f, -0.8f, 0.7f, -1.24f, 1.2f, -1.17f)
                close()
                moveTo(3.99f, 7.14f)
                curveToRelative(-2.41f, 1.91f, -2.48f, 5.15f, -1.34f, 7.32f)
                arcToRelative(4.89f, 4.89f, 0f, false, false, 4.42f, 2.77f)
                curveToRelative(0.54f, 0f, 0.94f, -0.01f, 1.24f, -0.03f)
                curveToRelative(0.94f, -0.03f, 1.11f, -0.04f, 2.42f, 0.48f)
                arcToRelative(5.6f, 5.6f, 0f, false, false, 5.12f, -0.47f)
                curveToRelative(1.39f, -0.87f, 2.19f, -2.88f, 2.05f, -4.52f)
                curveToRelative(-0.08f, -0.98f, 0f, -1.36f, 0.09f, -1.86f)
                curveToRelative(0.06f, -0.33f, 0.13f, -0.7f, 0.17f, -1.34f)
                arcToRelative(7.1f, 7.1f, 0f, false, false, -1.05f, -3.81f)
                arcToRelative(7.63f, 7.63f, 0f, false, false, -2.72f, -2.85f)
                arcToRelative(6.18f, 6.18f, 0f, false, false, -5.86f, -0.15f)
                arcToRelative(7.15f, 7.15f, 0f, false, false, -3.07f, 3f)
                arcToRelative(5.1f, 5.1f, 0f, false, true, -1.47f, 1.46f)
                close()
                moveToRelative(10.91f, 3.33f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -8.99f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 8.99f, 0f)
                close()
            }
        }.build()
        return _FoodEgg20!!
    }

@Suppress("ObjectPropertyName")
private var _FoodEgg20: ImageVector? = null
