package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FoodEgg24: ImageVector
    get() {
        if (_FoodEgg24 != null) {
            return _FoodEgg24!!
        }
        _FoodEgg24 = ImageVector.Builder(
            name = "FoodEgg24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 12.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                curveTo(11.01f, 10f, 10f, 11f, 10f, 12.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
                moveTo(7f, 12.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -11f, 0f)
                close()
                moveToRelative(5.5f, -4f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(-6.29f, -2f)
                arcTo(8.38f, 8.38f, 0f, false, true, 13.5f, 2f)
                curveToRelative(4.76f, 0f, 8.5f, 4.22f, 8.5f, 9.28f)
                curveToRelative(0f, 0.56f, -0.05f, 1.12f, -0.14f, 1.66f)
                curveToRelative(-0.05f, 0.34f, -0.04f, 0.7f, 0.03f, 1.08f)
                arcToRelative(6.75f, 6.75f, 0f, false, true, -9.62f, 7.3f)
                arcToRelative(4.4f, 4.4f, 0f, false, false, -2.57f, -0.4f)
                curveToRelative(-0.3f, 0.06f, -0.63f, 0.08f, -0.95f, 0.08f)
                curveTo(4.97f, 21f, 2f, 17.7f, 2f, 13.75f)
                arcToRelative(7.38f, 7.38f, 0f, false, true, 3.16f, -6.14f)
                curveToRelative(0.45f, -0.3f, 0.81f, -0.68f, 1.05f, -1.12f)
                close()
                moveToRelative(7.29f, -3f)
                arcToRelative(6.88f, 6.88f, 0f, false, false, -5.97f, 3.72f)
                arcTo(4.8f, 4.8f, 0f, false, true, 6f, 8.85f)
                arcToRelative(5.88f, 5.88f, 0f, false, false, -2.5f, 4.9f)
                curveToRelative(0f, 3.23f, 2.4f, 5.75f, 5.25f, 5.75f)
                curveToRelative(0.25f, 0f, 0.5f, -0.02f, 0.73f, -0.05f)
                arcToRelative(5.9f, 5.9f, 0f, false, true, 3.45f, 0.51f)
                arcToRelative(5.25f, 5.25f, 0f, false, false, 7.48f, -5.67f)
                arcToRelative(4.64f, 4.64f, 0f, false, true, -0.03f, -1.6f)
                curveToRelative(0.08f, -0.46f, 0.12f, -0.93f, 0.12f, -1.41f)
                curveToRelative(0f, -4.37f, -3.2f, -7.78f, -7f, -7.78f)
                close()
            }
        }.build()
        return _FoodEgg24!!
    }

@Suppress("ObjectPropertyName")
private var _FoodEgg24: ImageVector? = null
