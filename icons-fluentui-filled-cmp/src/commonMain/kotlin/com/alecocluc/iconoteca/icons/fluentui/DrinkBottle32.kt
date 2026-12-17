package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DrinkBottle32: ImageVector
    get() {
        if (_DrinkBottle32 != null) {
            return _DrinkBottle32!!
        }
        _DrinkBottle32 = ImageVector.Builder(
            name = "DrinkBottle32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 13.5f, 2f)
                horizontalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0.88f, 4.84f)
                curveToRelative(0.2f, 1.02f, 0.88f, 1.86f, 1.9f, 2.87f)
                arcToRelative(8.99f, 8.99f, 0f, false, true, 3.72f, 7.4f)
                verticalLineTo(26f)
                arcToRelative(4f, 4f, 0f, false, true, -6.5f, 3.12f)
                arcToRelative(3.98f, 3.98f, 0f, false, true, -5f, 0f)
                arcTo(4f, 4f, 0f, false, true, 7f, 26f)
                verticalLineToRelative(-8.8f)
                arcToRelative(4.3f, 4.3f, 0f, false, true, 0f, -0.2f)
                arcToRelative(8.97f, 8.97f, 0f, false, true, 3.3f, -6.97f)
                curveToRelative(1.22f, -1.18f, 2.03f, -2.08f, 2.24f, -3.22f)
                arcTo(2.5f, 2.5f, 0f, false, true, 11f, 4.5f)
                close()
                moveToRelative(2.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(-1.33f, 7f)
                horizontalLineToRelative(7.57f)
                curveToRelative(-1.02f, -1.02f, -2.03f, -2.2f, -2.33f, -3.8f)
                horizontalLineToRelative(-2.9f)
                curveToRelative(-0.31f, 1.6f, -1.31f, 2.78f, -2.34f, 3.8f)
                close()
                moveTo(9f, 26f)
                arcToRelative(2f, 2f, 0f, false, false, 3.67f, 1.1f)
                arcToRelative(1f, 1f, 0f, false, true, 1.66f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, 3.34f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 1.66f, 0f)
                arcTo(2f, 2f, 0f, false, false, 23f, 26f)
                verticalLineToRelative(-2f)
                horizontalLineTo(9f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _DrinkBottle32!!
    }

@Suppress("ObjectPropertyName")
private var _DrinkBottle32: ImageVector? = null
