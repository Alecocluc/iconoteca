package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DrinkBottleOff32: ImageVector
    get() {
        if (_DrinkBottleOff32 != null) {
            return _DrinkBottleOff32!!
        }
        _DrinkBottleOff32 = ImageVector.Builder(
            name = "DrinkBottleOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(24.98f, 26.4f)
                lineToRelative(3.31f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.4f)
                lineToRelative(-26f, -26f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 1.4f)
                lineToRelative(7.14f, 7.15f)
                arcToRelative(9.1f, 9.1f, 0f, false, false, -0.3f, 0.34f)
                arcTo(8.97f, 8.97f, 0f, false, false, 7f, 17.2f)
                verticalLineTo(26f)
                arcToRelative(4f, 4f, 0f, false, false, 6.5f, 3.12f)
                arcToRelative(3.98f, 3.98f, 0f, false, false, 5f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 6.48f, -2.73f)
                close()
                moveToRelative(-2.4f, -2.4f)
                lineToRelative(0.42f, 0.41f)
                verticalLineTo(26f)
                arcToRelative(2f, 2f, 0f, false, true, -3.67f, 1.1f)
                arcToRelative(1f, 1f, 0f, false, false, -1.66f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -3.34f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -1.66f, 0f)
                arcTo(2f, 2f, 0f, false, true, 9f, 26f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(13.59f)
                close()
                moveTo(25f, 17.2f)
                verticalLineToRelative(4.26f)
                lineTo(14.54f, 11f)
                horizontalLineToRelative(5.2f)
                curveToRelative(-1.02f, -1.02f, -2.02f, -2.2f, -2.33f, -3.8f)
                horizontalLineToRelative(-2.9f)
                arcToRelative(6f, 6f, 0f, false, true, -1.22f, 2.55f)
                lineToRelative(-1.43f, -1.43f)
                curveToRelative(0.35f, -0.48f, 0.58f, -0.97f, 0.68f, -1.51f)
                arcTo(2.5f, 2.5f, 0f, false, true, 13.5f, 2f)
                horizontalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0.88f, 4.84f)
                curveToRelative(0.2f, 1.02f, 0.88f, 1.86f, 1.9f, 2.87f)
                arcToRelative(8.99f, 8.99f, 0f, false, true, 3.72f, 7.4f)
                verticalLineToRelative(0.09f)
                close()
                moveTo(13.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _DrinkBottleOff32!!
    }

@Suppress("ObjectPropertyName")
private var _DrinkBottleOff32: ImageVector? = null
