package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Turborepo: ImageVector
    get() {
        if (_Turborepo != null) {
            return _Turborepo!!
        }
        _Turborepo = ImageVector.Builder(
            name = "Turborepo",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.9906f, 4.1957f)
                curveToRelative(-4.2998f, 0f, -7.7981f, 3.501f, -7.7981f, 7.8043f)
                reflectiveCurveToRelative(3.4983f, 7.8043f, 7.7981f, 7.8043f)
                curveToRelative(4.2999f, 0f, 7.7982f, -3.501f, 7.7982f, -7.8043f)
                reflectiveCurveToRelative(-3.4983f, -7.8043f, -7.7982f, -7.8043f)
                moveToRelative(0f, 11.843f)
                curveToRelative(-2.229f, 0f, -4.0356f, -1.8079f, -4.0356f, -4.0387f)
                reflectiveCurveToRelative(1.8065f, -4.0387f, 4.0356f, -4.0387f)
                reflectiveCurveTo(16.0262f, 9.7692f, 16.0262f, 12f)
                reflectiveCurveToRelative(-1.8065f, 4.0388f, -4.0356f, 4.0388f)
                moveToRelative(0.6534f, -13.1249f)
                verticalLineTo(0f)
                curveTo(18.9726f, 0.3386f, 24f, 5.5822f, 24f, 12f)
                reflectiveCurveToRelative(-5.0274f, 11.66f, -11.356f, 12f)
                verticalLineToRelative(-2.9139f)
                curveToRelative(4.7167f, -0.3372f, 8.4516f, -4.2814f, 8.4516f, -9.0861f)
                reflectiveCurveToRelative(-3.735f, -8.749f, -8.4516f, -9.0861f)
                moveTo(5.113f, 17.9586f)
                curveToRelative(-1.2502f, -1.4446f, -2.0562f, -3.2845f, -2.2f, -5.3046f)
                horizontalLineTo(0f)
                curveToRelative(0.151f, 2.8266f, 1.2808f, 5.3917f, 3.051f, 7.3668f)
                lineToRelative(2.0606f, -2.0622f)
                close()
                moveTo(11.3372f, 24f)
                verticalLineToRelative(-2.9139f)
                curveToRelative(-2.02f, -0.1439f, -3.8584f, -0.949f, -5.3019f, -2.2018f)
                lineToRelative(-2.0606f, 2.0623f)
                curveToRelative(1.975f, 1.773f, 4.538f, 2.9022f, 7.361f, 3.0534f)
                close()
            }
        }.build()
        return _Turborepo!!
    }

@Suppress("ObjectPropertyName")
private var _Turborepo: ImageVector? = null
