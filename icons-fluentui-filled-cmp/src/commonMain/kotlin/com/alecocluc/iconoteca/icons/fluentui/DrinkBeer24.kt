package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DrinkBeer24: ImageVector
    get() {
        if (_DrinkBeer24 != null) {
            return _DrinkBeer24!!
        }
        _DrinkBeer24 = ImageVector.Builder(
            name = "DrinkBeer24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.25f, 2f)
                arcTo(3.25f, 3.25f, 0f, false, false, 4f, 5.25f)
                verticalLineToRelative(14.5f)
                curveTo(4f, 20.99f, 5f, 22f, 6.25f, 22f)
                horizontalLineToRelative(9f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(18f)
                horizontalLineToRelative(1.25f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-5.5f)
                curveTo(22f, 7.45f, 20.54f, 6f, 18.75f, 6f)
                horizontalLineTo(17.5f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(11.5f, 14.5f)
                horizontalLineTo(17.5f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(1.25f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                close()
                moveTo(16f, 6f)
                horizontalLineTo(5.5f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(7f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(6f)
                close()
                moveToRelative(-7.5f, 4f)
                verticalLineToRelative(7f)
                arcTo(0.75f, 0.75f, 0f, false, true, 7f, 17f)
                verticalLineToRelative(-7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(3f, 0f)
                verticalLineToRelative(7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(3f, 0f)
                verticalLineToRelative(7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
            }
        }.build()
        return _DrinkBeer24!!
    }

@Suppress("ObjectPropertyName")
private var _DrinkBeer24: ImageVector? = null
