package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Eclipseadoptium: ImageVector
    get() {
        if (_Eclipseadoptium != null) {
            return _Eclipseadoptium!!
        }
        _Eclipseadoptium = ImageVector.Builder(
            name = "Eclipseadoptium",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11.98f, 14.013f)
                lineToRelative(-2.632f, 5.729f)
                lineToRelative(6.813f, 3.058f)
                curveToRelative(-1.55f, -2.754f, -2.82f, -5.852f, -4.18f, -8.787f)
                close()
                moveToRelative(11.033f, 4.645f)
                lineTo(16.277f, 4.064f)
                arcToRelative(3.952f, 3.952f, 0f, false, true, -0.387f, 1.471f)
                lineToRelative(-3.6f, 7.82f)
                lineToRelative(3.871f, 8.361f)
                arcToRelative(3.76f, 3.76f, 0f, false, false, 3.445f, 2.245f)
                arcToRelative(3.734f, 3.734f, 0f, false, false, 3.755f, -3.755f)
                curveToRelative(0f, -0.542f, -0.155f, -1.045f, -0.348f, -1.548f)
                close()
                moveTo(15.735f, 3.755f)
                arcTo(3.734f, 3.734f, 0f, false, false, 11.982f, 0f)
                curveTo(10.51f, 0f, 9.27f, 0.852f, 8.65f, 2.052f)
                curveTo(6.119f, 7.582f, 3.544f, 13.127f, 0.988f, 18.658f)
                curveToRelative(-0.232f, 0.464f, -0.348f, 1.006f, -0.348f, 1.587f)
                arcTo(3.734f, 3.734f, 0f, false, false, 4.394f, 24f)
                arcToRelative(3.76f, 3.76f, 0f, false, false, 3.445f, -2.245f)
                lineToRelative(7.587f, -16.413f)
                curveToRelative(0.193f, -0.503f, 0.31f, -1.045f, 0.31f, -1.587f)
                close()
            }
        }.build()
        return _Eclipseadoptium!!
    }

@Suppress("ObjectPropertyName")
private var _Eclipseadoptium: ImageVector? = null
