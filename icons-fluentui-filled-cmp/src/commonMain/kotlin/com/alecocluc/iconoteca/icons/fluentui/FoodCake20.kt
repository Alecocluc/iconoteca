package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FoodCake20: ImageVector
    get() {
        if (_FoodCake20 != null) {
            return _FoodCake20!!
        }
        _FoodCake20 = ImageVector.Builder(
            name = "FoodCake20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                curveToRelative(-0.77f, 0f, -1.28f, 0.53f, -1.57f, 1.02f)
                curveToRelative(-0.3f, 0.5f, -0.45f, 1.07f, -0.47f, 1.44f)
                curveToRelative(-0.04f, 0.74f, 0.07f, 1.39f, 0.44f, 1.86f)
                curveToRelative(0.38f, 0.49f, 0.96f, 0.67f, 1.6f, 0.67f)
                curveToRelative(0.64f, 0f, 1.22f, -0.2f, 1.6f, -0.7f)
                curveToRelative(0.37f, -0.47f, 0.49f, -1.11f, 0.44f, -1.83f)
                arcToRelative(3.56f, 3.56f, 0f, false, false, -0.47f, -1.43f)
                curveTo(11.28f, 2.55f, 10.77f, 2f, 10f, 2f)
                close()
                moveTo(3f, 9.78f)
                lineToRelative(3.2f, 2.94f)
                arcToRelative(1f, 1f, 0f, false, false, 1.43f, -0.07f)
                lineToRelative(0.86f, -0.98f)
                arcToRelative(2f, 2f, 0f, false, true, 3f, 0f)
                lineToRelative(0.86f, 0.98f)
                arcToRelative(1f, 1f, 0f, false, false, 1.43f, 0.07f)
                lineToRelative(3.2f, -2.94f)
                arcTo(2f, 2f, 0f, false, false, 15f, 8f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -1.99f, 1.79f)
                close()
                moveTo(17f, 11.14f)
                lineToRelative(-2.54f, 2.33f)
                arcToRelative(2f, 2f, 0f, false, true, -2.85f, -0.15f)
                lineToRelative(-0.86f, -0.97f)
                arcToRelative(1f, 1f, 0f, false, false, -1.5f, 0f)
                lineToRelative(-0.86f, 0.97f)
                arcToRelative(2f, 2f, 0f, false, true, -2.85f, 0.15f)
                lineTo(3f, 11.14f)
                verticalLineTo(16f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(17f)
                verticalLineToRelative(-4.86f)
                close()
            }
        }.build()
        return _FoodCake20!!
    }

@Suppress("ObjectPropertyName")
private var _FoodCake20: ImageVector? = null
