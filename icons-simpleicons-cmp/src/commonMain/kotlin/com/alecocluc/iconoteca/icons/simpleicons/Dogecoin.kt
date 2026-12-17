package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Dogecoin: ImageVector
    get() {
        if (_Dogecoin != null) {
            return _Dogecoin!!
        }
        _Dogecoin = ImageVector.Builder(
            name = "Dogecoin",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.288f, 7.908f)
                horizontalLineToRelative(-1.715f)
                verticalLineToRelative(3.38f)
                horizontalLineToRelative(2.697f)
                verticalLineToRelative(1.415f)
                horizontalLineToRelative(-2.697f)
                verticalLineToRelative(3.38f)
                horizontalLineToRelative(1.799f)
                curveToRelative(0.462f, 0f, 3.794f, 0.052f, 3.789f, -3.933f)
                curveToRelative(-0.005f, -3.984f, -3.232f, -4.242f, -3.873f, -4.242f)
                close()
                moveTo(12f, 0f)
                curveTo(5.373f, 0f, 0f, 5.373f, 0f, 12f)
                reflectiveCurveToRelative(5.373f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.373f, 12f, -12f)
                reflectiveCurveTo(18.627f, 0f, 12f, 0f)
                close()
                moveToRelative(0.472f, 18.481f)
                horizontalLineTo(8.126f)
                verticalLineToRelative(-5.778f)
                horizontalLineTo(6.594f)
                verticalLineToRelative(-1.415f)
                horizontalLineToRelative(1.532f)
                verticalLineTo(5.511f)
                horizontalLineToRelative(3.73f)
                curveToRelative(0.882f, 0f, 6.727f, -0.183f, 6.727f, 6.594f)
                curveToRelative(-0.001f, 6.888f, -6.111f, 6.376f, -6.111f, 6.376f)
                close()
            }
        }.build()
        return _Dogecoin!!
    }

@Suppress("ObjectPropertyName")
private var _Dogecoin: ImageVector? = null
