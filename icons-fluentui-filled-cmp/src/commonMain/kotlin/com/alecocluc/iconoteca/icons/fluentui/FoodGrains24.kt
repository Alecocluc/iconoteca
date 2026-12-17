package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FoodGrains24: ImageVector
    get() {
        if (_FoodGrains24 != null) {
            return _FoodGrains24!!
        }
        _FoodGrains24 = ImageVector.Builder(
            name = "FoodGrains24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.61f, 2.29f)
                arcToRelative(0.93f, 0.93f, 0f, false, false, -1.22f, 0f)
                arcTo(7.2f, 7.2f, 0f, false, false, 8.9f, 7.57f)
                curveToRelative(0f, 0.19f, 0.11f, 0.36f, 0.28f, 0.45f)
                arcToRelative(9.06f, 9.06f, 0f, false, true, 2.4f, 1.83f)
                curveToRelative(0.23f, 0.24f, 0.62f, 0.24f, 0.84f, 0f)
                arcToRelative(9.04f, 9.04f, 0f, false, true, 2.4f, -1.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.28f, -0.45f)
                arcToRelative(7.2f, 7.2f, 0f, false, false, -2.49f, -5.28f)
                close()
                moveToRelative(-0.6f, 15.75f)
                arcToRelative(8.16f, 8.16f, 0f, false, true, 8.16f, -4.06f)
                curveToRelative(0.49f, 0.07f, 0.85f, 0.5f, 0.81f, 1f)
                arcTo(7.6f, 7.6f, 0f, false, true, 13.41f, 22f)
                horizontalLineTo(10.6f)
                arcToRelative(7.6f, 7.6f, 0f, false, true, -7.57f, -7.01f)
                arcToRelative(0.94f, 0.94f, 0f, false, true, 0.81f, -1f)
                arcTo(8.16f, 8.16f, 0f, false, true, 12f, 18.03f)
                close()
                moveToRelative(7.64f, -5.11f)
                arcToRelative(9.9f, 9.9f, 0f, false, false, -5.13f, 1.16f)
                arcToRelative(8.61f, 8.61f, 0f, false, false, -2.32f, 1.78f)
                curveToRelative(-0.1f, 0.11f, -0.3f, 0.11f, -0.4f, 0f)
                arcToRelative(8.6f, 8.6f, 0f, false, false, -2.32f, -1.78f)
                arcToRelative(9.9f, 9.9f, 0f, false, false, -5.11f, -1.16f)
                arcToRelative(8.66f, 8.66f, 0f, false, true, -1.35f, -3.8f)
                arcToRelative(0.96f, 0.96f, 0f, false, true, 0.87f, -1.04f)
                curveToRelative(2.46f, -0.2f, 4.5f, 0.28f, 6.35f, 1.84f)
                curveToRelative(0.82f, 0.7f, 1.38f, 1.54f, 1.76f, 2.26f)
                curveToRelative(0.38f, -0.72f, 0.94f, -1.56f, 1.77f, -2.26f)
                curveToRelative(1.84f, -1.56f, 3.9f, -2.04f, 6.35f, -1.84f)
                curveToRelative(0.53f, 0.04f, 0.93f, 0.5f, 0.88f, 1.04f)
                arcToRelative(8.66f, 8.66f, 0f, false, true, -1.35f, 3.8f)
                close()
            }
        }.build()
        return _FoodGrains24!!
    }

@Suppress("ObjectPropertyName")
private var _FoodGrains24: ImageVector? = null
