package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FoodApple20: ImageVector
    get() {
        if (_FoodApple20 != null) {
            return _FoodApple20!!
        }
        _FoodApple20 = ImageVector.Builder(
            name = "FoodApple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.16f, 2.97f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.32f, -0.94f)
                arcToRelative(3.18f, 3.18f, 0f, false, false, -1.86f, 1.9f)
                curveToRelative(-0.05f, 0.11f, -0.1f, 0.23f, -0.13f, 0.34f)
                arcTo(4f, 4f, 0f, false, false, 6.2f, 2.14f)
                curveToRelative(-0.58f, 0.01f, -1.04f, 0.48f, -1.06f, 1.06f)
                arcTo(3.99f, 3.99f, 0f, false, false, 6.3f, 6.14f)
                lineToRelative(0.03f, 0.03f)
                arcTo(4f, 4f, 0f, false, false, 3.2f, 9.76f)
                verticalLineToRelative(0.07f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 1f, 4.75f)
                lineToRelative(0.36f, 0.66f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.03f, 0.05f)
                lineToRelative(1f, 1.4f)
                arcToRelative(2.69f, 2.69f, 0f, false, false, 4.09f, 0.34f)
                arcToRelative(0.46f, 0.46f, 0f, false, true, 0.64f, 0f)
                arcToRelative(2.69f, 2.69f, 0f, false, false, 4.09f, -0.34f)
                lineToRelative(1f, -1.4f)
                arcToRelative(0.51f, 0.51f, 0f, false, false, 0.03f, -0.05f)
                lineToRelative(0.36f, -0.66f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 1f, -4.75f)
                verticalLineToRelative(-0.07f)
                arcToRelative(4f, 4f, 0f, false, false, -4.64f, -3.63f)
                lineToRelative(-1.66f, 0.28f)
                curveToRelative(0.01f, -0.68f, 0.13f, -1.45f, 0.4f, -2.1f)
                curveToRelative(0.28f, -0.67f, 0.7f, -1.15f, 1.26f, -1.34f)
                close()
                moveToRelative(-5.25f, 6f)
                curveToRelative(-0.27f, 0.1f, -0.54f, 0.27f, -0.72f, 0.6f)
                curveToRelative(-0.18f, 0.36f, -0.31f, 0.93f, -0.2f, 1.87f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.99f, 0.12f)
                curveToRelative(-0.13f, -1.06f, 0f, -1.86f, 0.31f, -2.45f)
                curveToRelative(0.32f, -0.6f, 0.8f, -0.93f, 1.28f, -1.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.32f, 0.94f)
                close()
            }
        }.build()
        return _FoodApple20!!
    }

@Suppress("ObjectPropertyName")
private var _FoodApple20: ImageVector? = null
