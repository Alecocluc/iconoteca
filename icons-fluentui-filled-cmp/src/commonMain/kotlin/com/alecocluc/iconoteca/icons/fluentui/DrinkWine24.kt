package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DrinkWine24: ImageVector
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
                moveTo(6.75f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(7f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, 5f, 5.7f)
                verticalLineToRelative(5.06f)
                lineToRelative(-2.25f, -0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                lineToRelative(3f, 0.01f)
                lineToRelative(3.5f, -0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(12.5f)
                verticalLineToRelative(-5.04f)
                curveToRelative(3.1f, -0.38f, 5.5f, -3.01f, 5.5f, -6.21f)
                verticalLineToRelative(-6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(6.75f)
                close()
                moveToRelative(0.75f, 5f)
                verticalLineTo(3.5f)
                horizontalLineToRelative(9f)
                verticalLineTo(7f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(8.18f, 2.7f)
                arcToRelative(3.73f, 3.73f, 0f, false, true, -2.91f, 2.97f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.2f, -0.98f)
                arcToRelative(2.74f, 2.74f, 0f, false, false, 2.13f, -2.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.98f, 0.19f)
                close()
            }
        }.build()
        return _DrinkWine24!!
    }

@Suppress("ObjectPropertyName")
private var _DrinkWine24: ImageVector? = null
