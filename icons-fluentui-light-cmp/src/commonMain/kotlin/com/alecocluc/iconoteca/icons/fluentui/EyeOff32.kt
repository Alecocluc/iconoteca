package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.EyeOff32: ImageVector
    get() {
        if (_EyeOff32 != null) {
            return _EyeOff32!!
        }
        _EyeOff32 = ImageVector.Builder(
            name = "EyeOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20.52f, 21.94f)
                lineToRelative(7.77f, 7.77f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.42f)
                lineToRelative(-26f, -26f)
                arcToRelative(1f, 1f, 0f, true, false, -1.42f, 1.42f)
                lineToRelative(5.16f, 5.15f)
                curveTo(3.33f, 12.14f, 2.08f, 17.11f, 2f, 17.38f)
                verticalLineToRelative(0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.98f, 0.22f)
                curveToRelative(0.07f, -0.29f, 1.2f, -5.02f, 5.14f, -8.06f)
                lineToRelative(3.93f, 3.93f)
                arcToRelative(5.99f, 5.99f, 0f, true, false, 8.46f, 8.46f)
                close()
                moveToRelative(-0.7f, -0.71f)
                arcToRelative(4.99f, 4.99f, 0f, true, true, -7.05f, -7.05f)
                lineToRelative(7.04f, 7.05f)
                close()
                moveToRelative(-4.27f, -9.21f)
                lineToRelative(1.02f, 1.01f)
                arcToRelative(5f, 5f, 0f, false, true, 4.4f, 4.4f)
                lineToRelative(1.01f, 1.02f)
                lineTo(22f, 18f)
                arcToRelative(6f, 6f, 0f, false, false, -6.45f, -5.98f)
                close()
                moveToRelative(-4.99f, -5f)
                lineToRelative(0.76f, 0.77f)
                curveTo(12.67f, 7.29f, 14.22f, 7f, 16f, 7f)
                curveToRelative(10.46f, 0f, 12.9f, 10.18f, 13f, 10.61f)
                curveToRelative(0.07f, 0.23f, 0.27f, 0.39f, 0.5f, 0.39f)
                horizontalLineToRelative(0.05f)
                lineToRelative(0.06f, -0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.38f, -0.6f)
                curveToRelative(-0.07f, -0.27f, -2.8f, -11.39f, -14f, -11.39f)
                curveToRelative(-2.09f, 0f, -3.89f, 0.39f, -5.43f, 1.03f)
                close()
            }
        }.build()
        return _EyeOff32!!
    }

@Suppress("ObjectPropertyName")
private var _EyeOff32: ImageVector? = null
