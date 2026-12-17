package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FoodCarrot20: ImageVector
    get() {
        if (_FoodCarrot20 != null) {
            return _FoodCarrot20!!
        }
        _FoodCarrot20 = ImageVector.Builder(
            name = "FoodCarrot20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.85f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(14f, 5.29f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                verticalLineToRelative(2.88f)
                arcToRelative(3.66f, 3.66f, 0f, false, false, -4.64f, 1.2f)
                lineToRelative(-6.09f, 8.95f)
                curveToRelative(-0.42f, 0.63f, -0.34f, 1.47f, 0.2f, 2f)
                curveToRelative(0.55f, 0.55f, 1.42f, 0.62f, 2.05f, 0.18f)
                lineToRelative(8.93f, -6.18f)
                arcTo(3.57f, 3.57f, 0f, false, false, 14.63f, 7f)
                horizontalLineToRelative(2.87f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-2.8f)
                lineToRelative(3.15f, -3.15f)
                close()
            }
        }.build()
        return _FoodCarrot20!!
    }

@Suppress("ObjectPropertyName")
private var _FoodCarrot20: ImageVector? = null
