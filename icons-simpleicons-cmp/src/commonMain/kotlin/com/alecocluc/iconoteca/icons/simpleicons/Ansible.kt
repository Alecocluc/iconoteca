package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Ansible: ImageVector
    get() {
        if (_Ansible != null) {
            return _Ansible!!
        }
        _Ansible = ImageVector.Builder(
            name = "Ansible",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.617f, 11.473f)
                lineToRelative(4.686f, 3.695f)
                lineToRelative(-3.102f, -7.662f)
                close()
                moveTo(12f, 0f)
                curveTo(5.371f, 0f, 0f, 5.371f, 0f, 12f)
                reflectiveCurveToRelative(5.371f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.371f, 12f, -12f)
                reflectiveCurveTo(18.629f, 0f, 12f, 0f)
                close()
                moveToRelative(5.797f, 17.305f)
                curveToRelative(-0.011f, 0.471f, -0.403f, 0.842f, -0.875f, 0.83f)
                curveToRelative(-0.236f, 0f, -0.416f, -0.09f, -0.664f, -0.293f)
                lineToRelative(-6.19f, -5f)
                lineToRelative(-2.079f, 5.203f)
                horizontalLineTo(6.191f)
                lineTo(11.438f, 5.44f)
                curveToRelative(0.124f, -0.314f, 0.427f, -0.52f, 0.764f, -0.506f)
                curveToRelative(0.326f, -0.014f, 0.63f, 0.189f, 0.742f, 0.506f)
                lineToRelative(4.774f, 11.494f)
                curveToRelative(0.045f, 0.111f, 0.08f, 0.234f, 0.08f, 0.348f)
                curveToRelative(-0.001f, 0.009f, -0.001f, 0.009f, -0.001f, 0.023f)
                close()
            }
        }.build()
        return _Ansible!!
    }

@Suppress("ObjectPropertyName")
private var _Ansible: ImageVector? = null
