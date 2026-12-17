package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FoodPizza24: ImageVector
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
                moveTo(5f, 4.66f)
                arcToRelative(2.6f, 2.6f, 0f, false, true, 2.82f, -2.65f)
                arcToRelative(20.78f, 20.78f, 0f, false, true, 13.45f, 6.83f)
                arcToRelative(2.6f, 2.6f, 0f, false, true, -0.48f, 3.85f)
                lineToRelative(-0.43f, 0.3f)
                lineToRelative(-0.36f, -0.54f)
                arcTo(17.55f, 17.55f, 0f, false, false, 5.74f, 5.16f)
                horizontalLineTo(5f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(13.77f, 8.65f)
                lineToRelative(0.38f, 0.56f)
                lineToRelative(-3.95f, 2.87f)
                lineToRelative(-0.2f, 0.15f)
                verticalLineToRelative(2.1f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineToRelative(-0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0.06f)
                verticalLineToRelative(1.5f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0.1f)
                lineToRelative(-1.43f, 1.04f)
                arcTo(2.25f, 2.25f, 0f, false, true, 5f, 19.81f)
                verticalLineTo(6.67f)
                horizontalLineToRelative(0.75f)
                curveToRelative(5.36f, 0f, 10.1f, 2.61f, 13.02f, 6.64f)
                close()
                moveTo(9f, 10.99f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(4f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(-4f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _FoodPizza24!!
    }

@Suppress("ObjectPropertyName")
private var _FoodPizza24: ImageVector? = null
