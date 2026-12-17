package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Pluralsight: ImageVector
    get() {
        if (_Pluralsight != null) {
            return _Pluralsight!!
        }
        _Pluralsight = ImageVector.Builder(
            name = "Pluralsight",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.72f, 1.755f)
                curveTo(10.08f, -0.301f, 3.811f, 2.625f, 1.771f, 8.25f)
                curveToRelative(-2.071f, 5.699f, 0.854f, 11.956f, 6.494f, 14.01f)
                curveToRelative(5.655f, 2.055f, 11.956f, -0.87f, 14.01f, -6.51f)
                curveToRelative(2.057f, -5.67f, -0.87f, -11.939f, -6.524f, -13.995f)
                horizontalLineToRelative(-0.031f)
                close()
                moveTo(12f, 24f)
                curveTo(5.4f, 24f, 0f, 18.6f, 0f, 12f)
                reflectiveCurveTo(5.4f, 0f, 12f, 0f)
                reflectiveCurveToRelative(12f, 5.4f, 12f, 12f)
                reflectiveCurveToRelative(-5.4f, 12f, -12f, 12f)
                moveTo(8.926f, 5.805f)
                verticalLineToRelative(12.391f)
                lineTo(19.68f, 12f)
                lineTo(8.926f, 5.805f)
                close()
                moveToRelative(1.049f, 1.769f)
                lineTo(17.625f, 12f)
                lineToRelative(-7.65f, 4.426f)
                verticalLineTo(7.574f)
                moveTo(6.449f, 7.155f)
                verticalLineToRelative(9.689f)
                lineTo(14.85f, 12f)
                lineTo(6.449f, 7.155f)
                close()
                moveToRelative(1.051f, 1.8f)
                lineTo(12.811f, 12f)
                lineTo(7.5f, 15.061f)
                verticalLineTo(8.939f)
            }
        }.build()
        return _Pluralsight!!
    }

@Suppress("ObjectPropertyName")
private var _Pluralsight: ImageVector? = null
