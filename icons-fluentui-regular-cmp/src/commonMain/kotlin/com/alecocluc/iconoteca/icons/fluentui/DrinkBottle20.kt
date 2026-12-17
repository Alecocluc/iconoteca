package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DrinkBottle20: ImageVector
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
                moveTo(8.5f, 2f)
                horizontalLineToRelative(3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.55f, 2.9f)
                curveToRelative(0.12f, 0.48f, 0.47f, 0.85f, 1.02f, 1.39f)
                lineToRelative(0.01f, 0.01f)
                curveToRelative(0.38f, 0.38f, 0.84f, 0.83f, 1.24f, 1.42f)
                lineToRelative(0.02f, 0.05f)
                arcToRelative(4.14f, 4.14f, 0f, false, true, 0.65f, 2.51f)
                lineToRelative(0.01f, 0.22f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -3.75f, 2.17f)
                arcToRelative(2.49f, 2.49f, 0f, false, true, -2.5f, 0f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5f, 15.5f)
                verticalLineToRelative(-5f)
                lineToRelative(0.01f, -0.22f)
                lineTo(5f, 10f)
                arcToRelative(4.3f, 4.3f, 0f, false, true, 1.63f, -3.33f)
                lineToRelative(0.33f, -0.34f)
                curveToRelative(0.53f, -0.55f, 0.88f, -0.92f, 1f, -1.43f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8.5f, 2f)
                close()
                moveTo(14f, 14f)
                verticalLineToRelative(-3.66f)
                arcToRelative(3.09f, 3.09f, 0f, false, false, -0.53f, -2.1f)
                arcToRelative(5.2f, 5.2f, 0f, false, false, -0.18f, -0.24f)
                horizontalLineTo(6.72f)
                arcTo(3.2f, 3.2f, 0f, false, false, 6f, 10.34f)
                lineTo(6f, 10.5f)
                verticalLineTo(14f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(-8f, 1f)
                verticalLineToRelative(0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.44f, 1.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.62f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.88f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.62f, 0f)
                arcTo(1.5f, 1.5f, 0f, false, false, 14f, 15.5f)
                verticalLineTo(15f)
                horizontalLineTo(6f)
                close()
                moveToRelative(5.05f, -10f)
                horizontalLineToRelative(-2.1f)
                curveToRelative(-0.15f, 0.87f, -0.7f, 1.45f, -1.23f, 1.99f)
                lineTo(7.7f, 7f)
                horizontalLineToRelative(4.67f)
                lineToRelative(-0.05f, -0.04f)
                curveToRelative(-0.53f, -0.53f, -1.1f, -1.1f, -1.27f, -1.96f)
                close()
                moveTo(8.5f, 4f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
            }
        }.build()
        return _DrinkBottle20!!
    }

@Suppress("ObjectPropertyName")
private var _DrinkBottle20: ImageVector? = null
