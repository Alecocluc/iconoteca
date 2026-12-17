package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DrinkBottleOff20: ImageVector
    get() {
        if (_DrinkBottleOff20 != null) {
            return _DrinkBottleOff20!!
        }
        _DrinkBottleOff20 = ImageVector.Builder(
            name = "DrinkBottleOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15f, 15.7f)
                lineToRelative(2.15f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(6.28f, 7f)
                arcToRelative(4.24f, 4.24f, 0f, false, false, -1.27f, 3.29f)
                lineTo(5f, 10.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.75f, 2.17f)
                arcToRelative(2.49f, 2.49f, 0f, false, false, 2.5f, 0f)
                arcToRelative(2.49f, 2.49f, 0f, false, false, 3.74f, -1.97f)
                close()
                moveTo(6f, 15f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.44f, 1.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.62f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.88f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.62f, 0f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6f, 15.5f)
                verticalLineTo(15f)
                close()
                moveToRelative(9f, -4.5f)
                verticalLineToRelative(2.38f)
                lineTo(9.12f, 7f)
                horizontalLineToRelative(3.25f)
                lineToRelative(-0.05f, -0.04f)
                curveToRelative(-0.53f, -0.53f, -1.1f, -1.1f, -1.27f, -1.96f)
                horizontalLineToRelative(-2.1f)
                curveToRelative(-0.08f, 0.5f, -0.3f, 0.9f, -0.58f, 1.25f)
                lineToRelative(-0.71f, -0.71f)
                curveToRelative(0.14f, -0.2f, 0.24f, -0.41f, 0.3f, -0.64f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8.5f, 2f)
                horizontalLineToRelative(3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.55f, 2.9f)
                curveToRelative(0.12f, 0.48f, 0.47f, 0.85f, 1.02f, 1.39f)
                lineToRelative(0.01f, 0.01f)
                curveToRelative(0.38f, 0.38f, 0.84f, 0.83f, 1.24f, 1.42f)
                lineToRelative(0.02f, 0.05f)
                arcToRelative(4.14f, 4.14f, 0f, false, true, 0.65f, 2.51f)
                lineToRelative(0.01f, 0.22f)
                close()
                moveTo(8.5f, 4f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
            }
        }.build()
        return _DrinkBottleOff20!!
    }

@Suppress("ObjectPropertyName")
private var _DrinkBottleOff20: ImageVector? = null
