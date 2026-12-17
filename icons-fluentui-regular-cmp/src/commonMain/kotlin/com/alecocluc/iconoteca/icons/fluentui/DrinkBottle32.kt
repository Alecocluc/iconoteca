package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DrinkBottle32: ImageVector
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
                moveTo(13.5f, 2f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.96f, 4.81f)
                curveToRelative(-0.2f, 1.14f, -1.02f, 2.04f, -2.23f, 3.22f)
                arcTo(9.04f, 9.04f, 0f, false, false, 7f, 17.2f)
                verticalLineTo(26f)
                arcToRelative(4f, 4f, 0f, false, false, 6.5f, 3.12f)
                arcToRelative(3.98f, 3.98f, 0f, false, false, 5f, 0f)
                arcTo(4f, 4f, 0f, false, false, 25f, 26f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -3f, -1.47f, -5.65f, -3.72f, -7.29f)
                curveToRelative(-1.02f, -1.01f, -1.7f, -1.85f, -1.9f, -2.87f)
                arcTo(2.5f, 2.5f, 0f, false, false, 18.5f, 2f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(13f, 4.5f)
                curveToRelative(0f, -0.28f, 0.23f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(6.74f, 6.5f)
                horizontalLineToRelative(-7.57f)
                curveToRelative(1.03f, -1.02f, 2.03f, -2.2f, 2.33f, -3.8f)
                horizontalLineToRelative(2.91f)
                curveToRelative(0.3f, 1.6f, 1.31f, 2.78f, 2.33f, 3.8f)
                close()
                moveToRelative(-9.49f, 2f)
                horizontalLineToRelative(11.5f)
                arcTo(6.97f, 6.97f, 0f, false, true, 23f, 17.2f)
                verticalLineTo(22f)
                horizontalLineTo(9f)
                verticalLineToRelative(-4.8f)
                arcToRelative(2.22f, 2.22f, 0f, false, true, 0f, -0.2f)
                curveToRelative(0f, -1.49f, 0.46f, -2.87f, 1.25f, -4f)
                close()
                moveTo(9f, 24f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, -3.67f, 1.1f)
                arcToRelative(1f, 1f, 0f, false, false, -1.66f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -3.34f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -1.66f, 0f)
                arcTo(2f, 2f, 0f, false, true, 9f, 26f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _DrinkBottle32!!
    }

@Suppress("ObjectPropertyName")
private var _DrinkBottle32: ImageVector? = null
