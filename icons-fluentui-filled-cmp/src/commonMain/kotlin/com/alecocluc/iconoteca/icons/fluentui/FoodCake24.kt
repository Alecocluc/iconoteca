package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FoodCake24: ImageVector
    get() {
        if (_FoodCake24 != null) {
            return _FoodCake24!!
        }
        _FoodCake24 = ImageVector.Builder(
            name = "FoodCake24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 7f)
                curveToRelative(1.71f, 0f, 2f, -1.34f, 2f, -2.44f)
                curveToRelative(0f, -1.1f, -0.74f, -3.06f, -2f, -3.06f)
                reflectiveCurveToRelative(-2f, 1.95f, -2f, 3.06f)
                curveToRelative(0f, 1.1f, 0.29f, 2.44f, 2f, 2.44f)
                close()
                moveToRelative(-8.5f, 3.25f)
                curveTo(3.5f, 9.01f, 4.5f, 8f, 5.75f, 8f)
                horizontalLineToRelative(12.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(0.88f)
                lineToRelative(-3.63f, 2.72f)
                curveToRelative(-0.4f, 0.3f, -0.95f, 0.33f, -1.39f, 0.08f)
                lineToRelative(-2.04f, -1.2f)
                curveToRelative(-0.9f, -0.53f, -2f, -0.5f, -2.88f, 0.06f)
                lineTo(8.8f, 13.92f)
                curveToRelative(-0.41f, 0.27f, -0.94f, 0.27f, -1.35f, 0f)
                lineTo(3.5f, 11.42f)
                verticalLineToRelative(-1.16f)
                close()
                moveToRelative(0f, 2.94f)
                verticalLineToRelative(5.31f)
                horizontalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-0.75f)
                verticalLineTo(13f)
                lineToRelative(-2.73f, 2.05f)
                curveToRelative(-0.9f, 0.67f, -2.1f, 0.73f, -3.05f, 0.17f)
                lineToRelative(-2.04f, -1.2f)
                curveToRelative(-0.4f, -0.24f, -0.91f, -0.23f, -1.3f, 0.03f)
                lineTo(9.6f, 15.18f)
                curveToRelative(-0.9f, 0.59f, -2.06f, 0.59f, -2.97f, 0.01f)
                lineToRelative(-3.14f, -2f)
                close()
            }
        }.build()
        return _FoodCake24!!
    }

@Suppress("ObjectPropertyName")
private var _FoodCake24: ImageVector? = null
