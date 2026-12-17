package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FoodCake12: ImageVector
    get() {
        if (_FoodCake12 != null) {
            return _FoodCake12!!
        }
        _FoodCake12 = ImageVector.Builder(
            name = "FoodCake12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.93f, 1.65f)
                curveToRelative(-0.18f, 0.3f, -0.29f, 0.64f, -0.3f, 0.88f)
                curveToRelative(-0.02f, 0.43f, 0.04f, 0.85f, 0.3f, 1.16f)
                curveToRelative(0.28f, 0.33f, 0.68f, 0.44f, 1.07f, 0.44f)
                curveToRelative(0.4f, 0f, 0.8f, -0.12f, 1.07f, -0.45f)
                curveToRelative(0.26f, -0.32f, 0.33f, -0.73f, 0.3f, -1.15f)
                arcToRelative(2.06f, 2.06f, 0f, false, false, -0.3f, -0.87f)
                curveTo(6.87f, 1.36f, 6.53f, 1f, 6f, 1f)
                reflectiveCurveToRelative(-0.88f, 0.36f, -1.07f, 0.65f)
                close()
                moveTo(3.5f, 5f)
                curveTo(2.67f, 5f, 2f, 5.67f, 2f, 6.5f)
                lineToRelative(1.87f, 1.46f)
                curveToRelative(0.08f, 0.07f, 0.2f, 0.07f, 0.3f, 0f)
                lineToRelative(1.1f, -0.78f)
                curveToRelative(0.44f, -0.31f, 1.02f, -0.31f, 1.46f, 0f)
                lineToRelative(1.1f, 0.79f)
                curveToRelative(0.1f, 0.06f, 0.22f, 0.06f, 0.3f, 0f)
                lineTo(10f, 6.5f)
                verticalLineTo(6.5f)
                curveTo(10f, 5.67f, 9.33f, 5f, 8.5f, 5f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(5.25f, 3.75f)
                lineTo(10f, 7.77f)
                verticalLineTo(10f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(2f)
                verticalLineTo(7.77f)
                lineToRelative(1.25f, 0.98f)
                curveToRelative(0.44f, 0.34f, 1.05f, 0.35f, 1.5f, 0.03f)
                lineTo(5.85f, 8f)
                curveToRelative(0.1f, -0.06f, 0.2f, -0.06f, 0.3f, 0f)
                lineToRelative(1.1f, 0.8f)
                curveToRelative(0.45f, 0.31f, 1.06f, 0.3f, 1.5f, -0.04f)
                close()
            }
        }.build()
        return _FoodCake12!!
    }

@Suppress("ObjectPropertyName")
private var _FoodCake12: ImageVector? = null
