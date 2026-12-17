package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Line: ImageVector
    get() {
        if (_Line != null) {
            return _Line!!
        }
        _Line = ImageVector.Builder(
            name = "Line",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.365f, 9.863f)
                curveToRelative(0.349f, 0f, 0.63f, 0.285f, 0.63f, 0.631f)
                curveToRelative(0f, 0.345f, -0.281f, 0.63f, -0.63f, 0.63f)
                horizontalLineTo(17.61f)
                verticalLineToRelative(1.125f)
                horizontalLineToRelative(1.755f)
                curveToRelative(0.349f, 0f, 0.63f, 0.283f, 0.63f, 0.63f)
                curveToRelative(0f, 0.344f, -0.281f, 0.629f, -0.63f, 0.629f)
                horizontalLineToRelative(-2.386f)
                curveToRelative(-0.345f, 0f, -0.627f, -0.285f, -0.627f, -0.629f)
                verticalLineTo(8.108f)
                curveToRelative(0f, -0.345f, 0.282f, -0.63f, 0.63f, -0.63f)
                horizontalLineToRelative(2.386f)
                curveToRelative(0.346f, 0f, 0.627f, 0.285f, 0.627f, 0.63f)
                curveToRelative(0f, 0.349f, -0.281f, 0.63f, -0.63f, 0.63f)
                horizontalLineTo(17.61f)
                verticalLineToRelative(1.125f)
                horizontalLineToRelative(1.755f)
                close()
                moveToRelative(-3.855f, 3.016f)
                curveToRelative(0f, 0.27f, -0.174f, 0.51f, -0.432f, 0.596f)
                curveToRelative(-0.064f, 0.021f, -0.133f, 0.031f, -0.199f, 0.031f)
                curveToRelative(-0.211f, 0f, -0.391f, -0.09f, -0.51f, -0.25f)
                lineToRelative(-2.443f, -3.317f)
                verticalLineToRelative(2.94f)
                curveToRelative(0f, 0.344f, -0.279f, 0.629f, -0.631f, 0.629f)
                curveToRelative(-0.346f, 0f, -0.626f, -0.285f, -0.626f, -0.629f)
                verticalLineTo(8.108f)
                curveToRelative(0f, -0.27f, 0.173f, -0.51f, 0.43f, -0.595f)
                curveToRelative(0.06f, -0.023f, 0.136f, -0.033f, 0.194f, -0.033f)
                curveToRelative(0.195f, 0f, 0.375f, 0.104f, 0.495f, 0.254f)
                lineToRelative(2.462f, 3.33f)
                verticalLineTo(8.108f)
                curveToRelative(0f, -0.345f, 0.282f, -0.63f, 0.63f, -0.63f)
                curveToRelative(0.345f, 0f, 0.63f, 0.285f, 0.63f, 0.63f)
                verticalLineToRelative(4.771f)
                close()
                moveToRelative(-5.741f, 0f)
                curveToRelative(0f, 0.344f, -0.282f, 0.629f, -0.631f, 0.629f)
                curveToRelative(-0.345f, 0f, -0.627f, -0.285f, -0.627f, -0.629f)
                verticalLineTo(8.108f)
                curveToRelative(0f, -0.345f, 0.282f, -0.63f, 0.63f, -0.63f)
                curveToRelative(0.346f, 0f, 0.628f, 0.285f, 0.628f, 0.63f)
                verticalLineToRelative(4.771f)
                close()
                moveToRelative(-2.466f, 0.629f)
                horizontalLineTo(4.917f)
                curveToRelative(-0.345f, 0f, -0.63f, -0.285f, -0.63f, -0.629f)
                verticalLineTo(8.108f)
                curveToRelative(0f, -0.345f, 0.285f, -0.63f, 0.63f, -0.63f)
                curveToRelative(0.348f, 0f, 0.63f, 0.285f, 0.63f, 0.63f)
                verticalLineToRelative(4.141f)
                horizontalLineToRelative(1.756f)
                curveToRelative(0.348f, 0f, 0.629f, 0.283f, 0.629f, 0.63f)
                curveToRelative(0f, 0.344f, -0.282f, 0.629f, -0.629f, 0.629f)
                moveTo(24f, 10.314f)
                curveTo(24f, 4.943f, 18.615f, 0.572f, 12f, 0.572f)
                reflectiveCurveTo(0f, 4.943f, 0f, 10.314f)
                curveToRelative(0f, 4.811f, 4.27f, 8.842f, 10.035f, 9.608f)
                curveToRelative(0.391f, 0.082f, 0.923f, 0.258f, 1.058f, 0.59f)
                curveToRelative(0.12f, 0.301f, 0.079f, 0.766f, 0.038f, 1.08f)
                lineToRelative(-0.164f, 1.02f)
                curveToRelative(-0.045f, 0.301f, -0.24f, 1.186f, 1.049f, 0.645f)
                curveToRelative(1.291f, -0.539f, 6.916f, -4.078f, 9.436f, -6.975f)
                curveTo(23.176f, 14.393f, 24f, 12.458f, 24f, 10.314f)
            }
        }.build()
        return _Line!!
    }

@Suppress("ObjectPropertyName")
private var _Line: ImageVector? = null
