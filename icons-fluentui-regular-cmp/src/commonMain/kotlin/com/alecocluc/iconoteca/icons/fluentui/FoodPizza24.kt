package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FoodPizza24: ImageVector
    get() {
        if (_FoodPizza24 != null) {
            return _FoodPizza24!!
        }
        _FoodPizza24 = ImageVector.Builder(
            name = "FoodPizza24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 10.99f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(5f, 2f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(-5f, 4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveTo(5f, 4.66f)
                arcToRelative(2.6f, 2.6f, 0f, false, true, 2.82f, -2.65f)
                arcToRelative(20.78f, 20.78f, 0f, false, true, 13.44f, 6.83f)
                arcToRelative(2.6f, 2.6f, 0f, false, true, -0.48f, 3.85f)
                lineToRelative(-5.28f, 3.83f)
                verticalLineTo(18.24f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.06f, 1.72f)
                curveToRelative(-0.2f, 0.83f, -0.93f, 1.53f, -1.94f, 1.53f)
                curveToRelative(-0.7f, 0f, -1.26f, -0.34f, -1.61f, -0.82f)
                lineToRelative(-1.33f, 0.96f)
                arcTo(2.25f, 2.25f, 0f, false, true, 5f, 19.81f)
                verticalLineTo(4.66f)
                close()
                moveToRelative(2.67f, -1.15f)
                curveToRelative(-0.6f, -0.06f, -1.17f, 0.44f, -1.17f, 1.15f)
                verticalLineToRelative(0.52f)
                curveToRelative(5.25f, 0.22f, 9.91f, 2.75f, 12.98f, 6.6f)
                lineToRelative(0.42f, -0.3f)
                curveToRelative(0.58f, -0.43f, 0.65f, -1.18f, 0.25f, -1.64f)
                arcTo(19.28f, 19.28f, 0f, false, false, 7.66f, 3.51f)
                close()
                moveTo(6.5f, 19.8f)
                curveToRelative(0f, 0.6f, 0.69f, 0.96f, 1.19f, 0.6f)
                curveToRelative(0.72f, -0.52f, 1.5f, -1.07f, 2.12f, -1.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.2f, 0.6f)
                curveToRelative(0f, 0.28f, 0.2f, 0.5f, 0.49f, 0.5f)
                curveToRelative(0.3f, 0f, 0.5f, -0.22f, 0.5f, -0.5f)
                verticalLineToRelative(-1.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                arcToRelative(0.25f, 0.25f, 0f, true, false, 0.5f, 0f)
                verticalLineToRelative(-2.12f)
                curveToRelative(0f, -0.23f, 0.12f, -0.45f, 0.31f, -0.6f)
                lineToRelative(3.96f, -2.86f)
                arcTo(16.04f, 16.04f, 0f, false, false, 6.5f, 6.68f)
                verticalLineToRelative(13.13f)
                close()
            }
        }.build()
        return _FoodPizza24!!
    }

@Suppress("ObjectPropertyName")
private var _FoodPizza24: ImageVector? = null
