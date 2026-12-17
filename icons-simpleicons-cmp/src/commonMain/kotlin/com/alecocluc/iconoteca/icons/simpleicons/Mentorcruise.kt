package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Mentorcruise: ImageVector
    get() {
        if (_Mentorcruise != null) {
            return _Mentorcruise!!
        }
        _Mentorcruise = ImageVector.Builder(
            name = "Mentorcruise",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.373f, 0f, 0f, 5.373f, 0f, 12f)
                reflectiveCurveToRelative(5.373f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.373f, 12f, -12f)
                reflectiveCurveTo(18.627f, 0f, 12f, 0f)
                close()
                moveToRelative(-0.387f, 3.791f)
                verticalLineToRelative(8.08f)
                horizontalLineTo(6.947f)
                curveToRelative(1.557f, -2.693f, 3.111f, -5.386f, 4.666f, -8.08f)
                close()
                moveToRelative(0.774f, 0f)
                curveToRelative(1.554f, 2.694f, 3.11f, 5.387f, 4.666f, 8.08f)
                horizontalLineToRelative(-4.666f)
                close()
                moveToRelative(-9.244f, 8.854f)
                horizontalLineToRelative(17.714f)
                lineToRelative(-1.68f, 2.91f)
                horizontalLineTo(4.823f)
                close()
                moveToRelative(2.125f, 3.683f)
                horizontalLineToRelative(13.464f)
                lineToRelative(-1.68f, 2.908f)
                horizontalLineTo(6.948f)
                close()
            }
        }.build()
        return _Mentorcruise!!
    }

@Suppress("ObjectPropertyName")
private var _Mentorcruise: ImageVector? = null
