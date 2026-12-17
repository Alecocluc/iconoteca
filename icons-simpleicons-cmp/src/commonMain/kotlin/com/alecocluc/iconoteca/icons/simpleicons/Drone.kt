package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Drone: ImageVector
    get() {
        if (_Drone != null) {
            return _Drone!!
        }
        _Drone = ImageVector.Builder(
            name = "Drone",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.07f, 13.633f)
                arcToRelative(3.07f, 3.07f, 0f, true, true, -6.14f, 0f)
                arcToRelative(3.07f, 3.07f, 0f, false, true, 6.14f, 0f)
                close()
                moveTo(12f, 1.856f)
                curveToRelative(5.359f, 0.042f, 11.452f, 3.82f, 12f, 10.94f)
                horizontalLineToRelative(-7.256f)
                reflectiveCurveTo(15.809f, 8.863f, 12f, 8.889f)
                reflectiveCurveToRelative(-4.744f, 3.907f, -4.744f, 3.907f)
                horizontalLineTo(0f)
                curveTo(0.353f, 5.802f, 6.344f, 1.812f, 12f, 1.856f)
                close()
                moveTo(12.05f, 22.144f)
                curveToRelative(-3.996f, 0.011f, -7.729f, -3.005f, -9.259f, -7.674f)
                horizontalLineToRelative(4.465f)
                reflectiveCurveToRelative(0.963f, 3.889f, 4.773f, 3.863f)
                reflectiveCurveToRelative(4.716f, -3.863f, 4.716f, -3.863f)
                horizontalLineToRelative(4.465f)
                curveToRelative(-0.995f, 4.94f, -5.164f, 7.664f, -9.159f, 7.674f)
                close()
            }
        }.build()
        return _Drone!!
    }

@Suppress("ObjectPropertyName")
private var _Drone: ImageVector? = null
