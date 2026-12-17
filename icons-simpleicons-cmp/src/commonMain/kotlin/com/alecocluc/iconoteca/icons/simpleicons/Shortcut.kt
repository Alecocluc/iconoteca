package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Shortcut: ImageVector
    get() {
        if (_Shortcut != null) {
            return _Shortcut!!
        }
        _Shortcut = ImageVector.Builder(
            name = "Shortcut",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 6f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(6f)
                arcToRelative(5.975f, 5.975f, 0f, false, false, -4.242f, 1.758f)
                arcToRelative(5.998f, 5.998f, 0f, false, false, 0f, 8.484f)
                lineToRelative(2.137f, 2.137f)
                arcTo(6.007f, 6.007f, 0f, false, false, 0f, 18f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(12f)
                arcToRelative(5.975f, 5.975f, 0f, false, false, 4.242f, -1.758f)
                arcToRelative(5.998f, 5.998f, 0f, false, false, 0f, -8.484f)
                lineToRelative(-2.137f, -2.137f)
                arcTo(6.002f, 6.002f, 0f, false, false, 24f, 6f)
                close()
                moveTo(3.404f, 20.598f)
                curveToRelative(-0.694f, -0.694f, -1.075f, -1.615f, -1.075f, -2.596f)
                reflectiveCurveToRelative(0.38f, -1.903f, 1.075f, -2.595f)
                arcToRelative(3.65f, 3.65f, 0f, false, true, 2.443f, -1.074f)
                lineToRelative(7.34f, 7.34f)
                horizontalLineTo(6f)
                arcToRelative(3.664f, 3.664f, 0f, false, true, -2.596f, -1.075f)
                close()
                moveToRelative(17.192f, -5.194f)
                curveTo(21.29f, 16.1f, 21.67f, 17.02f, 21.67f, 18f)
                reflectiveCurveToRelative(-0.38f, 1.904f, -1.075f, 2.596f)
                arcTo(3.644f, 3.644f, 0f, false, true, 18f, 21.67f)
                arcToRelative(3.64f, 3.64f, 0f, false, true, -2.596f, -1.075f)
                lineToRelative(-12f, -11.998f)
                curveTo(2.71f, 7.904f, 2.33f, 6.983f, 2.33f, 6.002f)
                reflectiveCurveToRelative(0.38f, -1.903f, 1.075f, -2.595f)
                curveTo(4.1f, 2.712f, 5.02f, 2.33f, 6f, 2.33f)
                reflectiveCurveToRelative(1.904f, 0.381f, 2.596f, 1.076f)
                lineToRelative(12f, 11.997f)
                close()
                moveToRelative(0f, -6.806f)
                arcToRelative(3.65f, 3.65f, 0f, false, true, -2.443f, 1.073f)
                lineToRelative(-7.34f, -7.342f)
                horizontalLineTo(18f)
                arcToRelative(3.64f, 3.64f, 0f, false, true, 2.596f, 1.075f)
                curveTo(21.29f, 4.1f, 21.67f, 5.02f, 21.67f, 6f)
                reflectiveCurveToRelative(-0.38f, 1.904f, -1.075f, 2.598f)
                close()
            }
        }.build()
        return _Shortcut!!
    }

@Suppress("ObjectPropertyName")
private var _Shortcut: ImageVector? = null
