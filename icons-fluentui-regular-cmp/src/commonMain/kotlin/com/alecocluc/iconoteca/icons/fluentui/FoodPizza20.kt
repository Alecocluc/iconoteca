package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FoodPizza20: ImageVector
    get() {
        if (_FoodPizza20 != null) {
            return _FoodPizza20!!
        }
        _FoodPizza20 = ImageVector.Builder(
            name = "FoodPizza20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(3.72f, 1.26f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(7.5f, 13.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveTo(4f, 3.96f)
                curveToRelative(0f, -1.1f, 0.9f, -2.03f, 2.03f, -1.96f)
                curveToRelative(4.45f, 0.28f, 8.35f, 1.77f, 11.4f, 4.7f)
                curveToRelative(0.87f, 0.82f, 0.7f, 2.17f, -0.2f, 2.86f)
                curveToRelative(-1.24f, 0.95f, -3.12f, 2.4f, -4.23f, 3.2f)
                verticalLineToRelative(1.74f)
                curveToRelative(0f, 0.72f, -0.55f, 1.5f, -1.5f, 1.5f)
                curveToRelative(-0.18f, 0f, -0.34f, -0.03f, -0.5f, -0.08f)
                verticalLineToRelative(0.09f)
                curveToRelative(0f, 0.7f, -0.55f, 1.49f, -1.5f, 1.49f)
                curveToRelative(-0.75f, 0f, -1.25f, -0.5f, -1.42f, -1.05f)
                lineTo(6.4f, 17.7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 16.5f)
                verticalLineTo(3.96f)
                close()
                moveToRelative(7f, 10.54f)
                curveToRelative(0f, 0.26f, 0.2f, 0.5f, 0.5f, 0.5f)
                reflectiveCurveToRelative(0.5f, -0.24f, 0.5f, -0.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.21f, -0.4f)
                curveToRelative(0.78f, -0.56f, 2.1f, -1.57f, 3.28f, -2.47f)
                arcTo(15.43f, 15.43f, 0f, false, false, 5f, 5.51f)
                verticalLineTo(16.5f)
                curveToRelative(0f, 0.41f, 0.47f, 0.64f, 0.8f, 0.4f)
                lineToRelative(2.4f, -1.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.8f, 0.4f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.25f, 0.2f, 0.5f, 0.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveToRelative(5.62f, -5.73f)
                curveToRelative(0.46f, -0.36f, 0.5f, -1f, 0.12f, -1.36f)
                curveToRelative(-2.86f, -2.72f, -6.52f, -4.15f, -10.77f, -4.4f)
                arcToRelative(0.93f, 0.93f, 0f, false, false, -0.97f, 0.95f)
                verticalLineToRelative(0.55f)
                curveToRelative(4.33f, 0.04f, 8.4f, 1.7f, 11.3f, 4.5f)
                lineToRelative(0.32f, -0.24f)
                close()
            }
        }.build()
        return _FoodPizza20!!
    }

@Suppress("ObjectPropertyName")
private var _FoodPizza20: ImageVector? = null
