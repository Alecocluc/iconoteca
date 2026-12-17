package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LaptopShield20: ImageVector
    get() {
        if (_LaptopShield20 != null) {
            return _LaptopShield20!!
        }
        _LaptopShield20 = ImageVector.Builder(
            name = "LaptopShield20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.12f, 9.96f)
                curveToRelative(0.2f, -0.19f, 0.56f, -0.19f, 0.76f, 0f)
                curveToRelative(0.5f, 0.49f, 1.48f, 1.26f, 2.68f, 1.41f)
                curveToRelative(0.24f, 0.04f, 0.44f, 0.22f, 0.44f, 0.44f)
                verticalLineToRelative(2.11f)
                curveToRelative(0f, 2.84f, -2.78f, 3.87f, -3.39f, 4.06f)
                arcToRelative(0.37f, 0.37f, 0f, false, true, -0.22f, 0f)
                curveToRelative(-0.6f, -0.19f, -3.39f, -1.22f, -3.39f, -4.06f)
                verticalLineToRelative(-2.1f)
                curveToRelative(0f, -0.23f, 0.2f, -0.41f, 0.44f, -0.45f)
                arcToRelative(5.07f, 5.07f, 0f, false, false, 2.68f, -1.4f)
                close()
                moveToRelative(-4f, 5.04f)
                curveToRelative(0.08f, 0.36f, 0.2f, 0.7f, 0.34f, 1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(8.62f)
                close()
                moveTo(15f, 5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(2.6f)
                arcToRelative(5.47f, 5.47f, 0f, false, true, -0.24f, -0.19f)
                lineToRelative(-0.19f, -0.17f)
                lineToRelative(-0.11f, -0.1f)
                curveToRelative(-0.14f, -0.1f, -0.3f, -0.19f, -0.46f, -0.24f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(1f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(10f)
                close()
            }
        }.build()
        return _LaptopShield20!!
    }

@Suppress("ObjectPropertyName")
private var _LaptopShield20: ImageVector? = null
