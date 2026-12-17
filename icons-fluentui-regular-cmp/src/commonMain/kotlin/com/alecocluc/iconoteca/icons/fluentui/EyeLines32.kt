package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EyeLines32: ImageVector
    get() {
        if (_EyeLines32 != null) {
            return _EyeLines32!!
        }
        _EyeLines32 = ImageVector.Builder(
            name = "EyeLines32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.63f, 6f)
                curveToRelative(1.93f, -1.19f, 4.36f, -2f, 7.37f, -2f)
                curveToRelative(5.37f, 0f, 8.89f, 2.58f, 11.03f, 5.27f)
                arcToRelative(16.53f, 16.53f, 0f, false, true, 2.78f, 5.23f)
                curveToRelative(0.1f, 0.35f, 0.2f, 0.73f, 0.2f, 1f)
                reflectiveCurveToRelative(-0.1f, 0.65f, -0.2f, 1f)
                arcToRelative(16.53f, 16.53f, 0f, false, true, -2.78f, 5.23f)
                arcTo(13.64f, 13.64f, 0f, false, true, 16f, 27f)
                curveToRelative(-3.01f, 0f, -5.44f, -0.81f, -7.37f, -2f)
                horizontalLineTo(16f)
                curveToRelative(4.63f, 0f, 7.62f, -2.2f, 9.47f, -4.52f)
                arcToRelative(14.53f, 14.53f, 0f, false, false, 2.42f, -4.53f)
                curveToRelative(0.07f, -0.25f, 0.1f, -0.39f, 0.1f, -0.44f)
                lineToRelative(0.01f, -0.01f)
                verticalLineToRelative(-0.01f)
                lineToRelative(-0.1f, -0.44f)
                arcToRelative(14.53f, 14.53f, 0f, false, false, -2.42f, -4.54f)
                arcTo(11.64f, 11.64f, 0f, false, false, 15.99f, 6f)
                horizontalLineTo(8.63f)
                close()
                moveToRelative(-2f, 1.5f)
                horizontalLineTo(16f)
                verticalLineToRelative(2f)
                horizontalLineTo(4.79f)
                arcToRelative(15.68f, 15.68f, 0f, false, true, 1.84f, -2f)
                close()
                moveToRelative(9.37f, 14f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                verticalLineTo(11f)
                horizontalLineTo(3.76f)
                curveToRelative(-0.43f, 0.71f, -0.77f, 1.4f, -1.03f, 2f)
                horizontalLineToRelative(10.15f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, 5f)
                horizontalLineTo(2.73f)
                curveToRelative(0.26f, 0.6f, 0.6f, 1.29f, 1.03f, 2f)
                horizontalLineTo(16f)
                verticalLineToRelative(1.5f)
                close()
                moveToRelative(0f, 0f)
                verticalLineToRelative(2f)
                horizontalLineTo(6.63f)
                arcToRelative(14.9f, 14.9f, 0f, false, true, -1.84f, -2f)
                horizontalLineTo(16f)
                close()
                moveToRelative(-3.87f, -7f)
                horizontalLineTo(2.19f)
                curveToRelative(-0.1f, 0.35f, -0.19f, 0.73f, -0.19f, 1f)
                reflectiveCurveToRelative(0.09f, 0.65f, 0.19f, 1f)
                horizontalLineToRelative(9.94f)
                arcToRelative(4.01f, 4.01f, 0f, false, true, 0f, -2f)
                close()
            }
        }.build()
        return _EyeLines32!!
    }

@Suppress("ObjectPropertyName")
private var _EyeLines32: ImageVector? = null
