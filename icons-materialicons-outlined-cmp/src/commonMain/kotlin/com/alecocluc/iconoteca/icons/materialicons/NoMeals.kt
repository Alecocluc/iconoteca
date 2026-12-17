package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.NoMeals: ImageVector
    get() {
        if (_NoMeals != null) {
            return _NoMeals!!
        }
        _NoMeals = ImageVector.Builder(
            name = "NoMeals",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 14f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.76f, 2.24f, -4f, 5f, -4f)
                verticalLineToRelative(16.17f)
                lineToRelative(-2f, -2f)
                verticalLineTo(14f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(4.49f, 9.31f)
                lineTo(10.02f, 12.85f)
                curveToRelative(-0.33f, 0.09f, -0.66f, 0.15f, -1.02f, 0.15f)
                verticalLineToRelative(9f)
                horizontalLineTo(7f)
                verticalLineToRelative(-9f)
                curveToRelative(-2.21f, 0f, -4f, -1.79f, -4f, -4f)
                verticalLineTo(5.83f)
                lineTo(0.69f, 3.51f)
                lineTo(2.1f, 2.1f)
                lineToRelative(19.8f, 19.8f)
                lineToRelative(-1.41f, 1.41f)
                close()
                moveTo(6.17f, 9f)
                lineTo(5f, 7.83f)
                verticalLineTo(9f)
                horizontalLineToRelative(1.17f)
                close()
                moveTo(9f, 2f)
                horizontalLineTo(7f)
                verticalLineToRelative(2.17f)
                lineToRelative(2f, 2f)
                verticalLineTo(2f)
                close()
                moveToRelative(4f, 7f)
                verticalLineTo(2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(6.17f)
                lineToRelative(1.85f, 1.85f)
                curveToRelative(0.09f, -0.33f, 0.15f, -0.66f, 0.15f, -1.02f)
                close()
            }
        }.build()
        return _NoMeals!!
    }

@Suppress("ObjectPropertyName")
private var _NoMeals: ImageVector? = null
