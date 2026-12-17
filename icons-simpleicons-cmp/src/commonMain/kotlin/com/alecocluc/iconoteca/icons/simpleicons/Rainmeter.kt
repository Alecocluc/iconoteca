package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Rainmeter: ImageVector
    get() {
        if (_Rainmeter != null) {
            return _Rainmeter!!
        }
        _Rainmeter = ImageVector.Builder(
            name = "Rainmeter",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.7f, 1.088f)
                lineTo(12f, 0f)
                lineToRelative(-0.7f, 1.088f)
                curveToRelative(-0.751f, 1.168f, -7.342f, 11.525f, -7.342f, 15.366f)
                curveTo(3.958f, 20.615f, 7.565f, 24f, 12f, 24f)
                reflectiveCurveToRelative(8.042f, -3.385f, 8.042f, -7.546f)
                curveToRelative(0f, -3.84f, -6.591f, -14.197f, -7.342f, -15.366f)
                close()
                moveTo(12f, 22.335f)
                curveToRelative(-3.516f, 0f, -6.377f, -2.638f, -6.377f, -5.881f)
                curveTo(5.623f, 13.908f, 9.732f, 6.756f, 12f, 3.1f)
                curveToRelative(2.268f, 3.656f, 6.377f, 10.809f, 6.377f, 13.355f)
                curveToRelative(0f, 3.242f, -2.861f, 5.88f, -6.377f, 5.88f)
                close()
                moveToRelative(4.957f, -6.017f)
                curveToRelative(0f, 2.548f, -2.22f, 4.615f, -4.957f, 4.615f)
                curveToRelative(-2.737f, 0f, -4.957f, -2.067f, -4.957f, -4.615f)
                curveToRelative(0f, -0.163f, 0.021f, -0.347f, 0.058f, -0.549f)
                curveToRelative(0f, 0f, 1.306f, -2.616f, 4.847f, 0f)
                curveToRelative(2.999f, 2.215f, 4.95f, 0f, 4.95f, 0f)
                curveToRelative(0.038f, 0.202f, 0.059f, 0.386f, 0.059f, 0.549f)
                close()
            }
        }.build()
        return _Rainmeter!!
    }

@Suppress("ObjectPropertyName")
private var _Rainmeter: ImageVector? = null
