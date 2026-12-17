package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Freelancermap: ImageVector
    get() {
        if (_Freelancermap != null) {
            return _Freelancermap!!
        }
        _Freelancermap = ImageVector.Builder(
            name = "Freelancermap",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.3723f, 0f, 0f, 5.3723f, 0f, 12f)
                reflectiveCurveToRelative(5.3723f, 12f, 12f, 12f)
                lineToRelative(-0.0115f, -1.3962f)
                horizontalLineTo(12f)
                curveToRelative(5.857f, 0f, 10.6038f, -4.7469f, 10.6038f, -10.6038f)
                horizontalLineTo(24f)
                curveToRelative(0f, -6.6277f, -5.3723f, -12f, -12f, -12f)
                moveToRelative(0f, 21.2054f)
                curveToRelative(-5.0838f, 0f, -9.2054f, -4.1216f, -9.2054f, -9.2054f)
                reflectiveCurveTo(6.9162f, 2.7923f, 12f, 2.7923f)
                reflectiveCurveToRelative(9.2054f, 4.1215f, 9.2054f, 9.2054f)
                reflectiveCurveTo(17.0838f, 21.203f, 12f, 21.203f)
                close()
                moveToRelative(6.3254f, -4.597f)
                curveToRelative(3.577f, -5.0492f, 0.173f, -10.2115f, -2.8639f, -11.6146f)
                curveToRelative(-3.6092f, 0.5747f, -6.8607f, 3.9254f, -7.2323f, 7.9108f)
                curveToRelative(2.8177f, 4.8162f, 8.5039f, 4.223f, 10.0985f, 3.7039f)
                moveToRelative(-9.9115f, -1.4493f)
                curveToRelative(0.2653f, 1.6362f, 0.7246f, 3.247f, 1.703f, 4.4377f)
                curveToRelative(3.4246f, 0.8839f, 6.45f, -0.7823f, 7.9431f, -2.6423f)
                curveToRelative(-3.15f, 1.463f, -6.6623f, 0.623f, -9.6438f, -1.7954f)
                moveTo(4.7054f, 9.0715f)
                curveToRelative(-1.897f, 4.9939f, 1.3246f, 9.1431f, 4.6754f, 10.3039f)
                curveToRelative(-1.0754f, -1.3108f, -1.8531f, -3.1639f, -2.0516f, -4.9985f)
                curveToRelative(-1.4307f, -1.4307f, -2.4115f, -3.2492f, -2.6261f, -5.3054f)
                moveTo(14.31f, 4.53f)
                curveToRelative(-3.09f, -1.0062f, -6.0508f, 0.1915f, -7.7423f, 1.7954f)
                curveToRelative(0.0438f, 2.0746f, 0.3761f, 3.6946f, 0.9092f, 5.07f)
                curveToRelative(0.7316f, -3.48f, 3.5516f, -6.3416f, 6.8331f, -6.863f)
            }
        }.build()
        return _Freelancermap!!
    }

@Suppress("ObjectPropertyName")
private var _Freelancermap: ImageVector? = null
