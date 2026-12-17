package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EyeOff32: ImageVector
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
                moveToRelative(20.53f, 21.94f)
                lineToRelative(7.76f, 7.77f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.42f)
                lineToRelative(-26f, -26f)
                arcToRelative(1f, 1f, 0f, true, false, -1.42f, 1.42f)
                lineTo(7.5f, 8.9f)
                arcToRelative(17.68f, 17.68f, 0f, false, false, -5.45f, 7.82f)
                arcToRelative(1f, 1f, 0f, false, false, 1.92f, 0.57f)
                curveToRelative(0.07f, -0.25f, 1.36f, -4.32f, 4.92f, -7f)
                lineToRelative(3.18f, 3.18f)
                arcTo(5.99f, 5.99f, 0f, false, false, 16f, 24f)
                curveToRelative(1.8f, 0f, 3.43f, -0.8f, 4.53f, -2.06f)
                close()
                moveToRelative(-1.42f, -1.42f)
                arcToRelative(4f, 4f, 0f, true, true, -5.63f, -5.63f)
                lineToRelative(5.63f, 5.63f)
                close()
                moveToRelative(-3.56f, -8.5f)
                lineToRelative(2.64f, 2.63f)
                curveToRelative(0.46f, 0.3f, 0.86f, 0.7f, 1.16f, 1.16f)
                lineToRelative(2.63f, 2.64f)
                lineTo(22f, 18f)
                arcToRelative(6f, 6f, 0f, false, false, -6.45f, -5.98f)
                close()
                moveTo(10.6f, 7.05f)
                lineToRelative(1.55f, 1.55f)
                curveTo(13.27f, 8.22f, 14.56f, 8f, 16f, 8f)
                curveToRelative(9.1f, 0f, 11.91f, 8.9f, 12.03f, 9.29f)
                arcTo(1f, 1f, 0f, false, false, 29f, 18f)
                verticalLineToRelative(-0.01f)
                arcToRelative(1f, 1f, 0f, false, false, 0.96f, -1.28f)
                curveTo(29.92f, 16.61f, 26.61f, 6f, 16f, 6f)
                curveToRelative(-2.07f, 0f, -3.87f, 0.4f, -5.41f, 1.05f)
                close()
            }
        }.build()
        return _EyeOff32!!
    }

@Suppress("ObjectPropertyName")
private var _EyeOff32: ImageVector? = null
