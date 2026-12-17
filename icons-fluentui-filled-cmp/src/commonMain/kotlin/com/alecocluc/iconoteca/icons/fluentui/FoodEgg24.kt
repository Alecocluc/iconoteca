package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FoodEgg24: ImageVector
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
                moveTo(13.5f, 2f)
                arcToRelative(8.38f, 8.38f, 0f, false, false, -7.29f, 4.5f)
                curveToRelative(-0.24f, 0.43f, -0.6f, 0.8f, -1.05f, 1.1f)
                arcTo(7.38f, 7.38f, 0f, false, false, 2f, 13.76f)
                curveTo(2f, 17.7f, 4.97f, 21f, 8.75f, 21f)
                curveToRelative(0.32f, 0f, 0.64f, -0.02f, 0.95f, -0.07f)
                curveToRelative(0.87f, -0.13f, 1.8f, 0f, 2.57f, 0.38f)
                arcTo(6.75f, 6.75f, 0f, false, false, 21.9f, 14f)
                arcToRelative(3.14f, 3.14f, 0f, false, true, -0.03f, -1.07f)
                curveToRelative(0.1f, -0.54f, 0.14f, -1.1f, 0.14f, -1.66f)
                curveTo(22f, 6.22f, 18.26f, 2f, 13.5f, 2f)
                close()
                moveToRelative(3.75f, 10.5f)
                arcToRelative(4.75f, 4.75f, 0f, true, true, -9.5f, 0f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, 9.5f, 0f)
                close()
            }
        }.build()
        return _FoodEgg24!!
    }

@Suppress("ObjectPropertyName")
private var _FoodEgg24: ImageVector? = null
