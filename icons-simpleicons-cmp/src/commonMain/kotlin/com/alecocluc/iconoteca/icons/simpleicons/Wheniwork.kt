package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Wheniwork: ImageVector
    get() {
        if (_Wheniwork != null) {
            return _Wheniwork!!
        }
        _Wheniwork = ImageVector.Builder(
            name = "Wheniwork",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 24f)
                curveTo(5.342f, 24f, 0f, 18.582f, 0f, 12f)
                curveTo(0f, 5.342f, 5.342f, 0f, 12f, 0f)
                reflectiveCurveToRelative(12f, 5.342f, 12f, 12f)
                curveToRelative(0f, 6.582f, -5.342f, 12f, -12f, 12f)
                close()
                moveToRelative(0f, -21.986f)
                curveToRelative(-5.497f, 0f, -9.987f, 4.489f, -9.987f, 9.986f)
                curveToRelative(0f, 5.498f, 4.49f, 9.988f, 9.987f, 9.988f)
                curveToRelative(5.498f, 0f, 9.987f, -4.49f, 9.987f, -9.988f)
                curveToRelative(0f, -5.497f, -4.489f, -9.986f, -9.987f, -9.986f)
                close()
                moveToRelative(5.885f, 11.148f)
                horizontalLineTo(9.213f)
                curveToRelative(-0.384f, 0f, -0.695f, -0.309f, -0.698f, -0.691f)
                verticalLineToRelative(-1.012f)
                curveToRelative(0f, -0.387f, 0.311f, -0.697f, 0.698f, -0.697f)
                horizontalLineToRelative(8.748f)
                curveToRelative(0.387f, 0f, 0.697f, 0.311f, 0.697f, 0.697f)
                verticalLineToRelative(1.006f)
                curveToRelative(-0.077f, 0.387f, -0.387f, 0.697f, -0.773f, 0.697f)
                close()
                moveToRelative(-2.246f, -3.871f)
                horizontalLineTo(6.891f)
                curveToRelative(-0.383f, 0.002f, -0.697f, -0.307f, -0.698f, -0.691f)
                verticalLineTo(7.59f)
                curveToRelative(0f, -0.311f, 0.31f, -0.621f, 0.697f, -0.621f)
                horizontalLineToRelative(8.748f)
                curveToRelative(0.31f, 0f, 0.62f, 0.311f, 0.62f, 0.619f)
                verticalLineToRelative(1.006f)
                curveToRelative(0.001f, 0.386f, -0.31f, 0.697f, -0.619f, 0.697f)
                close()
                moveToRelative(-8.748f, 5.418f)
                horizontalLineToRelative(8.748f)
                curveToRelative(0.388f, 0f, 0.696f, 0.311f, 0.696f, 0.697f)
                verticalLineToRelative(1.006f)
                curveToRelative(0.002f, 0.383f, -0.309f, 0.695f, -0.691f, 0.697f)
                horizontalLineTo(6.891f)
                curveToRelative(-0.388f, -0.076f, -0.697f, -0.387f, -0.697f, -0.773f)
                verticalLineTo(15.33f)
                curveToRelative(-0.001f, -0.31f, 0.309f, -0.621f, 0.697f, -0.621f)
                close()
            }
        }.build()
        return _Wheniwork!!
    }

@Suppress("ObjectPropertyName")
private var _Wheniwork: ImageVector? = null
