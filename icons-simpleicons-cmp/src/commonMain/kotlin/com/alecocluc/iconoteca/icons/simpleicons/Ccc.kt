package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Ccc: ImageVector
    get() {
        if (_Ccc != null) {
            return _Ccc!!
        }
        _Ccc = ImageVector.Builder(
            name = "Ccc",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3.4f)
                curveTo(5.814f, 3.4f, 0.8f, 7.253f, 0.8f, 12f)
                curveToRelative(0f, 4.75f, 5.014f, 8.6f, 11.2f, 8.6f)
                reflectiveCurveToRelative(11.2f, -3.85f, 11.2f, -8.6f)
                curveToRelative(0f, -4.747f, -5.015f, -8.6f, -11.2f, -8.6f)
                moveTo(24f, 12f)
                curveToRelative(0f, 5.19f, -5.374f, 9.4f, -12f, 9.4f)
                reflectiveCurveTo(0f, 17.19f, 0f, 12f)
                reflectiveCurveToRelative(5.374f, -9.4f, 12f, -9.4f)
                reflectiveCurveTo(24f, 6.81f, 24f, 12f)
                moveTo(10f, 7f)
                curveToRelative(-2.83f, 0f, -5.026f, 2.229f, -5.026f, 5f)
                curveToRelative(0f, 2.882f, 2.487f, 4.997f, 5.026f, 4.997f)
                verticalLineTo(15.44f)
                curveToRelative(-1.708f, 0f, -3.442f, -1.36f, -3.445f, -3.44f)
                curveTo(6.547f, 9.65f, 8.476f, 8.544f, 10f, 8.544f)
                close()
                moveToRelative(3.8f, 0f)
                curveToRelative(-2.83f, 0f, -5.026f, 2.229f, -5.026f, 5f)
                curveToRelative(0f, 2.882f, 2.484f, 4.997f, 5.026f, 4.997f)
                verticalLineTo(15.44f)
                curveToRelative(-1.705f, 0f, -3.442f, -1.36f, -3.447f, -3.44f)
                curveToRelative(-0.007f, -2.35f, 1.923f, -3.456f, 3.447f, -3.456f)
                close()
                moveToRelative(3.8f, 0.003f)
                curveToRelative(-2.83f, 0f, -5.026f, 2.23f, -5.026f, 4.997f)
                curveToRelative(0f, 2.886f, 2.487f, 5f, 5.026f, 5f)
                verticalLineToRelative(-1.56f)
                curveToRelative(-1.708f, 0f, -3.442f, -1.358f, -3.448f, -3.44f)
                curveToRelative(-0.005f, -2.35f, 1.924f, -3.456f, 3.448f, -3.456f)
                close()
            }
        }.build()
        return _Ccc!!
    }

@Suppress("ObjectPropertyName")
private var _Ccc: ImageVector? = null
