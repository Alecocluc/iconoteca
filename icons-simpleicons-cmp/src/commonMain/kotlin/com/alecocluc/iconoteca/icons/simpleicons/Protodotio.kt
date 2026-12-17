package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Protodotio: ImageVector
    get() {
        if (_Protodotio != null) {
            return _Protodotio!!
        }
        _Protodotio = ImageVector.Builder(
            name = "Protodotio",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 11.997f)
                curveToRelative(-0.728f, 0f, -1.316f, -0.59f, -1.316f, -1.317f)
                reflectiveCurveTo(11.272f, 9.363f, 12f, 9.363f)
                reflectiveCurveToRelative(1.316f, 0.589f, 1.316f, 1.316f)
                reflectiveCurveToRelative(-0.588f, 1.318f, -1.316f, 1.318f)
                close()
                moveToRelative(2.916f, -0.021f)
                curveToRelative(0f, -2.828f, -1.109f, -5.397f, -2.916f, -7.298f)
                curveToRelative(-1.807f, 1.9f, -2.916f, 4.47f, -2.916f, 7.298f)
                curveToRelative(0f, 1.297f, 0.234f, 2.535f, 0.66f, 3.683f)
                curveToRelative(-0.618f, 0.9f, -1.074f, 2.16f, -1.275f, 3.616f)
                curveToRelative(0.639f, -0.767f, 1.422f, -1.306f, 2.292f, -1.591f)
                curveToRelative(0.363f, 0.555f, 0.78f, 1.096f, 1.239f, 1.574f)
                curveToRelative(0.461f, -0.494f, 0.876f, -1.02f, 1.239f, -1.59f)
                curveToRelative(0.87f, 0.271f, 1.653f, 0.826f, 2.29f, 1.576f)
                curveToRelative(-0.199f, -1.456f, -0.655f, -2.716f, -1.275f, -3.615f)
                curveToRelative(0.427f, -1.155f, 0.66f, -2.385f, 0.66f, -3.69f)
                lineToRelative(0.002f, 0.037f)
                close()
                moveTo(12f, 22f)
                curveTo(6.477f, 22f, 2f, 17.523f, 2f, 12f)
                reflectiveCurveTo(6.477f, 2f, 12f, 2f)
                reflectiveCurveToRelative(10f, 4.477f, 10f, 10f)
                reflectiveCurveToRelative(-4.477f, 10f, -10f, 10f)
                close()
                moveToRelative(0f, -22f)
                curveTo(5.373f, 0f, 0f, 5.373f, 0f, 12f)
                reflectiveCurveToRelative(5.373f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.373f, 12f, -12f)
                reflectiveCurveTo(18.627f, 0f, 12f, 0f)
                close()
            }
        }.build()
        return _Protodotio!!
    }

@Suppress("ObjectPropertyName")
private var _Protodotio: ImageVector? = null
