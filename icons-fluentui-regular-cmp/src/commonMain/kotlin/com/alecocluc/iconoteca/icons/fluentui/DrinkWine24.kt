package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DrinkWine24: ImageVector
    get() {
        if (_DrinkWine24 != null) {
            return _DrinkWine24!!
        }
        _DrinkWine24 = ImageVector.Builder(
            name = "DrinkWine24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.93f, 9.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.47f, -0.28f)
                arcToRelative(2.48f, 2.48f, 0f, false, true, -1.95f, 1.98f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.31f, 1.47f)
                arcToRelative(3.98f, 3.98f, 0f, false, false, 3.1f, -3.17f)
                close()
                moveTo(6f, 2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 3.2f, -2.4f, 5.83f, -5.5f, 6.2f)
                verticalLineToRelative(5.06f)
                lineToRelative(2.75f, -0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                lineToRelative(-3.5f, 0.01f)
                lineToRelative(-3f, -0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(11f)
                verticalLineToRelative(-5.05f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, -5f, -5.7f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(1.5f, 0.75f)
                verticalLineToRelative(2.75f)
                horizontalLineToRelative(9f)
                verticalLineTo(3.5f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(0f, 6.25f)
                curveTo(7.5f, 12.1f, 9.4f, 14f, 11.75f, 14f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 4.75f, -4.75f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _DrinkWine24!!
    }

@Suppress("ObjectPropertyName")
private var _DrinkWine24: ImageVector? = null
