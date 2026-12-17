package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LaptopShield16: ImageVector
    get() {
        if (_LaptopShield16 != null) {
            return _LaptopShield16!!
        }
        _LaptopShield16 = ImageVector.Builder(
            name = "LaptopShield16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.12f, 6.96f)
                curveToRelative(0.2f, -0.19f, 0.56f, -0.19f, 0.76f, 0f)
                curveToRelative(0.5f, 0.49f, 1.48f, 1.26f, 2.68f, 1.42f)
                curveToRelative(0.24f, 0.03f, 0.44f, 0.2f, 0.44f, 0.43f)
                verticalLineToRelative(2.11f)
                curveToRelative(0f, 2.84f, -2.78f, 3.87f, -3.39f, 4.06f)
                arcToRelative(0.37f, 0.37f, 0f, false, true, -0.22f, 0f)
                curveTo(10.79f, 14.8f, 8f, 13.76f, 8f, 10.92f)
                verticalLineToRelative(-2.1f)
                curveToRelative(0f, -0.23f, 0.2f, -0.41f, 0.44f, -0.45f)
                arcToRelative(5.07f, 5.07f, 0f, false, false, 2.68f, -1.4f)
                close()
                moveTo(7f, 11f)
                curveToRelative(0f, 0.36f, 0.05f, 0.69f, 0.12f, 1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(7f)
                close()
                moveToRelative(4.5f, -8f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(2.1f)
                arcToRelative(5.47f, 5.47f, 0f, false, true, -0.24f, -0.19f)
                lineToRelative(-0.19f, -0.17f)
                lineToRelative(-0.11f, -0.1f)
                curveToRelative(-0.14f, -0.1f, -0.3f, -0.19f, -0.46f, -0.24f)
                verticalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(7f)
                verticalLineToRelative(1f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 8.5f)
                verticalLineToRelative(-4f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(7f)
                close()
            }
        }.build()
        return _LaptopShield16!!
    }

@Suppress("ObjectPropertyName")
private var _LaptopShield16: ImageVector? = null
