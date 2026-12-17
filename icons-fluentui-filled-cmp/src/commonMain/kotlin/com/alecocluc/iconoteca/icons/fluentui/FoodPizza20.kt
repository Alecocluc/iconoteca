package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FoodPizza20: ImageVector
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
                moveTo(4f, 3.96f)
                curveToRelative(0f, -1.1f, 0.9f, -2.03f, 2.03f, -1.96f)
                curveToRelative(4.45f, 0.28f, 8.35f, 1.77f, 11.4f, 4.7f)
                curveToRelative(0.87f, 0.82f, 0.7f, 2.17f, -0.2f, 2.86f)
                lineToRelative(-0.25f, 0.19f)
                lineToRelative(-0.4f, -0.44f)
                verticalLineTo(9.3f)
                arcTo(16.37f, 16.37f, 0f, false, false, 4.88f, 4.5f)
                horizontalLineTo(4f)
                verticalLineToRelative(-0.55f)
                close()
                moveTo(4f, 5.5f)
                verticalLineTo(16.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.4f, 1.2f)
                lineTo(8f, 16.5f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, -0.06f)
                verticalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                verticalLineToRelative(-2.24f)
                curveToRelative(0.82f, -0.6f, 2.09f, -1.56f, 3.19f, -2.4f)
                lineToRelative(-0.33f, -0.37f)
                arcTo(15.37f, 15.37f, 0f, false, false, 4.87f, 5.5f)
                horizontalLineTo(4f)
                close()
                moveToRelative(4.25f, 2.74f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(2.97f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(-2.96f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
            }
        }.build()
        return _FoodPizza20!!
    }

@Suppress("ObjectPropertyName")
private var _FoodPizza20: ImageVector? = null
