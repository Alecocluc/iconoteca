package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.CoffeeMaker: ImageVector
    get() {
        if (_CoffeeMaker != null) {
            return _CoffeeMaker!!
        }
        _CoffeeMaker = ImageVector.Builder(
            name = "CoffeeMaker",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 7f)
                verticalLineTo(4f)
                horizontalLineToRelative(2f)
                verticalLineTo(2f)
                horizontalLineTo(4f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-4.03f)
                arcTo(4.966f, 4.966f, 0f, false, false, 18f, 16f)
                verticalLineToRelative(-5f)
                horizontalLineTo(8f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.64f, 0.81f, 3.09f, 2.03f, 4f)
                horizontalLineTo(6f)
                verticalLineTo(4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(10f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 9f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
            }
        }.build()
        return _CoffeeMaker!!
    }

@Suppress("ObjectPropertyName")
private var _CoffeeMaker: ImageVector? = null
