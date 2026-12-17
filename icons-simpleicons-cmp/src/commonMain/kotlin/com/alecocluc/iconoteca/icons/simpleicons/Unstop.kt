package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Unstop: ImageVector
    get() {
        if (_Unstop != null) {
            return _Unstop!!
        }
        _Unstop = ImageVector.Builder(
            name = "Unstop",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.394f, 0f, 0f, 5.394f, 0f, 12f)
                reflectiveCurveToRelative(5.394f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.394f, 12f, -12f)
                reflectiveCurveTo(18.606f, 0f, 12f, 0f)
                close()
                moveToRelative(-1.2f, 16.86f)
                horizontalLineTo(8.303f)
                verticalLineToRelative(-1.127f)
                curveToRelative(-0.715f, 1.091f, -1.588f, 1.552f, -2.897f, 1.552f)
                curveToRelative(-2.085f, 0f, -3.248f, -1.2f, -3.248f, -3.333f)
                verticalLineTo(7.248f)
                horizontalLineToRelative(2.509f)
                verticalLineToRelative(6.182f)
                curveToRelative(0f, 1.164f, 0.533f, 1.722f, 1.6f, 1.722f)
                curveToRelative(1.224f, 0f, 2.012f, -0.752f, 2.012f, -1.891f)
                verticalLineTo(7.236f)
                horizontalLineToRelative(2.509f)
                verticalLineToRelative(9.625f)
                close()
                moveToRelative(8.533f, 0f)
                verticalLineToRelative(-5.939f)
                curveToRelative(0f, -1.14f, -0.533f, -1.721f, -1.6f, -1.721f)
                curveToRelative(-1.224f, 0f, -2.012f, 0.752f, -2.012f, 1.89f)
                verticalLineToRelative(5.77f)
                horizontalLineToRelative(-2.509f)
                verticalLineTo(7.237f)
                horizontalLineToRelative(2.497f)
                verticalLineTo(8.63f)
                curveToRelative(0.715f, -1.09f, 1.588f, -1.551f, 2.897f, -1.551f)
                curveToRelative(2.085f, 0f, 3.249f, 1.2f, 3.249f, 3.333f)
                verticalLineToRelative(6.449f)
                close()
            }
        }.build()
        return _Unstop!!
    }

@Suppress("ObjectPropertyName")
private var _Unstop: ImageVector? = null
