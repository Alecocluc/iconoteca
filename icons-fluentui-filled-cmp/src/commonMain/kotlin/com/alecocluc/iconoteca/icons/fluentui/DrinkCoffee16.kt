package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DrinkCoffee16: ImageVector
    get() {
        if (_DrinkCoffee16 != null) {
            return _DrinkCoffee16!!
        }
        _DrinkCoffee16 = ImageVector.Builder(
            name = "DrinkCoffee16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                curveToRelative(0f, 1f, 0.69f, 1.52f, 1.16f, 1.87f)
                lineToRelative(0.04f, 0.03f)
                curveToRelative(0.53f, 0.4f, 0.8f, 0.63f, 0.8f, 1.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                curveToRelative(0f, -1f, -0.69f, -1.52f, -1.16f, -1.87f)
                lineTo(3.8f, 1.6f)
                curveTo(3.27f, 1.2f, 3f, 0.97f, 3f, 0.5f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                curveToRelative(0f, 1f, 0.69f, 1.52f, 1.16f, 1.87f)
                lineToRelative(0.04f, 0.03f)
                curveToRelative(0.53f, 0.4f, 0.8f, 0.63f, 0.8f, 1.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                curveToRelative(0f, -1f, -0.69f, -1.52f, -1.16f, -1.87f)
                lineTo(6.8f, 1.6f)
                curveTo(6.27f, 1.2f, 6f, 0.97f, 6f, 0.5f)
                close()
                moveTo(8.5f, 0f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                curveToRelative(0f, 0.47f, 0.27f, 0.7f, 0.8f, 1.1f)
                lineToRelative(0.04f, 0.03f)
                curveToRelative(0.47f, 0.35f, 1.16f, 0.87f, 1.16f, 1.87f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                curveToRelative(0f, -0.47f, -0.27f, -0.7f, -0.8f, -1.1f)
                lineToRelative(-0.04f, -0.03f)
                curveTo(8.69f, 2.02f, 8f, 1.5f, 8f, 0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(2f, 5.9f)
                curveToRelative(0f, -0.5f, 0.4f, -0.9f, 0.9f, -0.9f)
                horizontalLineToRelative(9.2f)
                curveToRelative(0.5f, 0f, 0.9f, 0.4f, 0.9f, 0.9f)
                verticalLineTo(6f)
                horizontalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                horizontalLineToRelative(-0.7f)
                arcTo(5.5f, 5.5f, 0f, false, true, 2f, 9.5f)
                verticalLineTo(5.9f)
                close()
                moveTo(12.98f, 10f)
                horizontalLineToRelative(0.52f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineTo(13f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.17f, 0f, 0.34f, -0.02f, 0.5f)
                close()
            }
        }.build()
        return _DrinkCoffee16!!
    }

@Suppress("ObjectPropertyName")
private var _DrinkCoffee16: ImageVector? = null
