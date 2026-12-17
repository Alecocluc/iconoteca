package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DrinkWine20: ImageVector
    get() {
        if (_DrinkWine20 != null) {
            return _DrinkWine20!!
        }
        _DrinkWine20 = ImageVector.Builder(
            name = "DrinkWine20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.45f, 8.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.98f, -0.17f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.05f, 2.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.16f, 1f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 2.87f, -2.88f)
                close()
                moveTo(5.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(8f)
                arcToRelative(5f, 5f, 0f, false, false, 4.5f, 5f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-4.02f)
                arcTo(5f, 5f, 0f, false, false, 15f, 8f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(6f, 5.5f)
                verticalLineTo(3f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(6f)
                close()
                moveToRelative(0f, 1f)
                horizontalLineToRelative(8f)
                verticalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(6.5f)
                close()
            }
        }.build()
        return _DrinkWine20!!
    }

@Suppress("ObjectPropertyName")
private var _DrinkWine20: ImageVector? = null
