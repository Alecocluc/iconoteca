package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Continente: ImageVector
    get() {
        if (_Continente != null) {
            return _Continente!!
        }
        _Continente = ImageVector.Builder(
            name = "Continente",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.9922f, 0f)
                curveTo(5.3736f, 0f, 0.0078f, 5.3814f, 0.0078f, 12f)
                curveToRelative(0f, 6.6334f, 5.3509f, 12f, 11.9844f, 12f)
                reflectiveCurveToRelative(12f, -5.3666f, 12f, -12f)
                reflectiveCurveToRelative(-5.3814f, -12f, -12f, -12f)
                moveToRelative(0f, 2.504f)
                curveToRelative(5.2472f, 0f, 9.5117f, 4.2637f, 9.5117f, 9.496f)
                curveToRelative(0f, 5.232f, -4.2645f, 9.5098f, -9.5117f, 9.5098f)
                reflectiveCurveTo(2.496f, 17.2618f, 2.496f, 12f)
                curveToRelative(0f, -5.2472f, 4.249f, -9.496f, 9.496f, -9.496f)
                moveToRelative(-0.0586f, 2.3847f)
                curveToRelative(-3.9354f, 0f, -7.127f, 3.1766f, -7.127f, 7.127f)
                reflectiveCurveToRelative(3.1916f, 7.1406f, 7.127f, 7.1406f)
                curveToRelative(1.9677f, 0f, 3.7551f, -0.7908f, 5.0371f, -2.088f)
                arcToRelative(1.89f, 1.89f, 0f, false, false, 0f, -2.6835f)
                curveToRelative(-0.7304f, -0.7455f, -1.9226f, -0.7455f, -2.668f, 0f)
                curveToRelative(-0.6111f, 0.6113f, -1.4449f, 0.9843f, -2.3691f, 0.9843f)
                curveToRelative(-1.8484f, 0f, -3.3398f, -1.52f, -3.3398f, -3.3535f)
                reflectiveCurveToRelative(1.4914f, -3.3398f, 3.3398f, -3.3398f)
                verticalLineToRelative(-0.0156f)
                curveToRelative(0.9242f, 0f, 1.758f, 0.3731f, 2.3691f, 0.9843f)
                curveToRelative(0.7305f, 0.7305f, 1.9227f, 0.7305f, 2.668f, 0f)
                reflectiveCurveToRelative(0.7453f, -1.9233f, 0f, -2.6836f)
                curveToRelative(-1.282f, -1.282f, -3.0694f, -2.0722f, -5.0371f, -2.0722f)
                moveToRelative(0.0586f, 5.7539f)
                curveToRelative(-0.7602f, 0f, -1.3711f, 0.6128f, -1.3711f, 1.373f)
                reflectiveCurveToRelative(0.6109f, 1.3711f, 1.371f, 1.3711f)
                curveToRelative(0.7604f, 0f, 1.3712f, -0.6258f, 1.3712f, -1.371f)
                curveToRelative(0f, -0.7454f, -0.6108f, -1.3731f, -1.3711f, -1.3731f)
            }
        }.build()
        return _Continente!!
    }

@Suppress("ObjectPropertyName")
private var _Continente: ImageVector? = null
