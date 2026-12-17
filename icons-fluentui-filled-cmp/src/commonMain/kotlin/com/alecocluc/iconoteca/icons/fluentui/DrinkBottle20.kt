package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DrinkBottle20: ImageVector
    get() {
        if (_DrinkBottle20 != null) {
            return _DrinkBottle20!!
        }
        _DrinkBottle20 = ImageVector.Builder(
            name = "DrinkBottle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 3.5f)
                curveToRelative(0f, 0.64f, 0.4f, 1.18f, 0.96f, 1.4f)
                curveToRelative(-0.12f, 0.5f, -0.47f, 0.88f, -1f, 1.43f)
                lineToRelative(-0.33f, 0.34f)
                arcToRelative(4.3f, 4.3f, 0f, false, false, -1.62f, 3.61f)
                lineTo(5f, 10.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.75f, 2.17f)
                arcToRelative(2.49f, 2.49f, 0f, false, false, 2.5f, 0f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15f, 15.5f)
                verticalLineToRelative(-5f)
                lineToRelative(-0.01f, -0.22f)
                arcToRelative(4.07f, 4.07f, 0f, false, false, -0.67f, -2.56f)
                curveToRelative(-0.4f, -0.6f, -0.86f, -1.04f, -1.24f, -1.42f)
                lineToRelative(-0.01f, -0.01f)
                curveToRelative(-0.55f, -0.54f, -0.9f, -0.9f, -1.02f, -1.4f)
                arcTo(1.5f, 1.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-3f)
                curveTo(7.67f, 2f, 7f, 2.67f, 7f, 3.5f)
                close()
                moveToRelative(-1f, 12f)
                verticalLineTo(15f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.44f, 1.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.62f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.88f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.62f, 0f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6f, 15.5f)
                close()
                moveTo(8.96f, 5f)
                horizontalLineToRelative(2.09f)
                curveToRelative(0.16f, 0.86f, 0.74f, 1.43f, 1.27f, 1.96f)
                lineToRelative(0.05f, 0.04f)
                horizontalLineTo(7.7f)
                lineToRelative(0.02f, -0.01f)
                curveTo(8.24f, 6.45f, 8.8f, 5.87f, 8.96f, 5f)
                close()
                moveToRelative(2.54f, -1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
            }
        }.build()
        return _DrinkBottle20!!
    }

@Suppress("ObjectPropertyName")
private var _DrinkBottle20: ImageVector? = null
