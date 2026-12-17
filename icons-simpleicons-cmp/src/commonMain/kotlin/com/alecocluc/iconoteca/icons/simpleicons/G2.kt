package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.G2: ImageVector
    get() {
        if (_G2 != null) {
            return _G2!!
        }
        _G2 = ImageVector.Builder(
            name = "G2",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(0.122f, 5.143f)
                curveToRelative(0.45f, 0f, 0.9f, 0.044f, 1.342f, 0.132f)
                lineToRelative(-1.342f, 2.806f)
                curveTo(9.962f, 8.08f, 8.203f, 9.84f, 8.203f, 12f)
                reflectiveCurveToRelative(1.76f, 3.92f, 3.92f, 3.92f)
                curveToRelative(0.937f, 0f, 1.844f, -0.338f, 2.553f, -0.951f)
                lineToRelative(1.483f, 2.572f)
                arcTo(6.856f, 6.856f, 0f, false, true, 5.266f, 12f)
                arcToRelative(6.856f, 6.856f, 0f, false, true, 6.856f, -6.856f)
                close()
                moveToRelative(3.498f, 0.49f)
                arcToRelative(1.262f, 1.262f, 0f, false, true, 0.026f, 0f)
                curveToRelative(0.427f, 0f, 0.792f, 0.113f, 1.101f, 0.34f)
                curveToRelative(0.31f, 0.229f, 0.466f, 0.546f, 0.466f, 0.946f)
                curveToRelative(0f, 0.639f, -0.36f, 1.03f, -1.035f, 1.376f)
                lineToRelative(-0.377f, 0.191f)
                curveToRelative(-0.403f, 0.204f, -0.602f, 0.385f, -0.657f, 0.706f)
                horizontalLineToRelative(2.05f)
                verticalLineToRelative(0.85f)
                horizontalLineToRelative(-3.101f)
                verticalLineToRelative(-0.144f)
                curveToRelative(0f, -0.526f, 0.103f, -0.96f, 0.314f, -1.306f)
                curveToRelative(0.211f, -0.345f, 0.576f, -0.65f, 1.102f, -0.917f)
                lineToRelative(0.242f, -0.117f)
                curveToRelative(0.427f, -0.216f, 0.538f, -0.401f, 0.538f, -0.625f)
                curveToRelative(0f, -0.266f, -0.228f, -0.458f, -0.6f, -0.458f)
                curveToRelative(-0.44f, 0f, -0.773f, 0.228f, -1.004f, 0.694f)
                lineToRelative(-0.592f, -0.595f)
                curveToRelative(0.13f, -0.279f, 0.338f, -0.502f, 0.619f, -0.675f)
                arcToRelative(1.7f, 1.7f, 0f, false, true, 0.908f, -0.266f)
                close()
                moveToRelative(-2.094f, 5.388f)
                horizontalLineToRelative(3.394f)
                lineToRelative(1.697f, 2.937f)
                lineToRelative(-1.697f, 2.94f)
                lineToRelative(-1.697f, -2.94f)
                horizontalLineTo(11.83f)
                lineToRelative(1.696f, -2.937f)
                close()
            }
        }.build()
        return _G2!!
    }

@Suppress("ObjectPropertyName")
private var _G2: ImageVector? = null
