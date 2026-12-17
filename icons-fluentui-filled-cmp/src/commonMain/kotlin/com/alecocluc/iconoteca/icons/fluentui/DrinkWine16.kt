package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DrinkWine16: ImageVector
    get() {
        if (_DrinkWine16 != null) {
            return _DrinkWine16!!
        }
        _DrinkWine16 = ImageVector.Builder(
            name = "DrinkWine16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(5f)
                arcToRelative(4f, 4f, 0f, false, false, 3.5f, 3.97f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.03f)
                verticalLineTo(14f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(-3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.03f)
                arcTo(4f, 4f, 0f, false, false, 12f, 6.5f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(5f, 4f)
                verticalLineTo(2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineTo(5f)
                close()
                moveToRelative(5.73f, 2.3f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.17f, 2.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.2f, -0.99f)
                arcTo(1.75f, 1.75f, 0f, false, false, 9.73f, 6.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0.11f)
                close()
            }
        }.build()
        return _DrinkWine16!!
    }

@Suppress("ObjectPropertyName")
private var _DrinkWine16: ImageVector? = null
