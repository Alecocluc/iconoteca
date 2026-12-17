package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DrinkBeer16: ImageVector
    get() {
        if (_DrinkBeer16 != null) {
            return _DrinkBeer16!!
        }
        _DrinkBeer16 = ImageVector.Builder(
            name = "DrinkBeer16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-5f)
                close()
                moveTo(7.5f, 6f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(6f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-5f)
                close()
                moveTo(5.25f, 1f)
                curveTo(4.01f, 1f, 3f, 2f, 3f, 3.25f)
                verticalLineTo(13.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(0.75f)
                curveTo(13.99f, 12f, 15f, 11f, 15f, 9.75f)
                verticalLineToRelative(-3.5f)
                curveTo(15f, 5.01f, 14f, 4f, 12.75f, 4f)
                horizontalLineTo(12f)
                verticalLineToRelative(-0.75f)
                curveTo(12f, 2.01f, 11f, 1f, 9.75f, 1f)
                horizontalLineToRelative(-4.5f)
                close()
                moveTo(12f, 5f)
                horizontalLineToRelative(0.75f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(12f)
                verticalLineTo(5f)
                close()
                moveTo(4f, 3.25f)
                curveTo(4f, 2.56f, 4.56f, 2f, 5.25f, 2f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineTo(4f)
                horizontalLineTo(4f)
                verticalLineToRelative(-0.75f)
                close()
                moveTo(4f, 5f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(5f)
                close()
            }
        }.build()
        return _DrinkBeer16!!
    }

@Suppress("ObjectPropertyName")
private var _DrinkBeer16: ImageVector? = null
