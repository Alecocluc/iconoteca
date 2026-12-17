package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Steinberg: ImageVector
    get() {
        if (_Steinberg != null) {
            return _Steinberg!!
        }
        _Steinberg = ImageVector.Builder(
            name = "Steinberg",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.4807f, 12.6291f)
                curveToRelative(0.6422f, -0.371f, 0.6422f, -1.0092f, 0f, -1.3792f)
                lineTo(14.711f, 8.4954f)
                curveToRelative(-0.6422f, -0.371f, -1.1952f, -0.052f, -1.1952f, 0.6901f)
                verticalLineToRelative(5.508f)
                curveToRelative(0f, 0.741f, 0.553f, 1.0601f, 1.1952f, 0.69f)
                close()
                moveToRelative(-7.4812f, -9.9036f)
                curveToRelative(5.1219f, 0f, 9.2745f, 4.1526f, 9.2745f, 9.2745f)
                reflectiveCurveToRelative(-4.1526f, 9.2745f, -9.2745f, 9.2745f)
                reflectiveCurveTo(2.726f, 17.122f, 2.726f, 12f)
                reflectiveCurveToRelative(4.1516f, -9.2745f, 9.2735f, -9.2745f)
                moveToRelative(0f, -2.7255f)
                curveTo(5.3834f, 0f, 0.0005f, 5.3829f, 0.0005f, 12f)
                reflectiveCurveToRelative(5.3829f, 12f, 12f, 12f)
                reflectiveCurveToRelative(11.999f, -5.3829f, 11.999f, -12f)
                reflectiveCurveToRelative(-5.3829f, -12f, -12f, -12f)
                close()
            }
        }.build()
        return _Steinberg!!
    }

@Suppress("ObjectPropertyName")
private var _Steinberg: ImageVector? = null
