package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Coin: ImageVector
    get() {
        if (_Coin != null) {
            return _Coin!!
        }
        _Coin = ImageVector.Builder(
            name = "Coin",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(205.79f, 67.42f)
                curveTo(185.9f, 57.48f, 158.27f, 52f, 128f, 52f)
                reflectiveCurveTo(70.1f, 57.48f, 50.21f, 67.42f)
                curveTo(31f, 77f, 20f, 90.35f, 20f, 104f)
                verticalLineToRelative(48f)
                curveToRelative(0f, 13.65f, 11f, 27f, 30.21f, 36.58f)
                curveTo(70.1f, 198.52f, 97.73f, 204f, 128f, 204f)
                reflectiveCurveToRelative(57.9f, -5.48f, 77.79f, -15.42f)
                curveTo(225f, 179f, 236f, 165.65f, 236f, 152f)
                verticalLineTo(104f)
                curveTo(236f, 90.35f, 225f, 77f, 205.79f, 67.42f)
                close()
                moveTo(128f, 60f)
                curveToRelative(61.77f, 0f, 100f, 22.84f, 100f, 44f)
                reflectiveCurveToRelative(-38.23f, 44f, -100f, 44f)
                reflectiveCurveTo(28f, 125.16f, 28f, 104f)
                reflectiveCurveTo(66.23f, 60f, 128f, 60f)
                close()
                moveTo(124f, 156f)
                verticalLineToRelative(40f)
                curveToRelative(-22f, -0.35f, -40.94f, -3.65f, -56f, -8.71f)
                verticalLineTo(147.65f)
                curveTo(84.23f, 152.75f, 103.44f, 155.62f, 124f, 156f)
                close()
                moveToRelative(8f, 0f)
                curveToRelative(20.56f, -0.33f, 39.77f, -3.2f, 56f, -8.3f)
                verticalLineToRelative(39.59f)
                curveToRelative(-15.06f, 5.06f, -33.95f, 8.36f, -56f, 8.71f)
                close()
                moveTo(28f, 152f)
                verticalLineTo(123.92f)
                curveToRelative(5.15f, 6.19f, 12.67f, 11.89f, 22.21f, 16.66f)
                curveToRelative(3.08f, 1.54f, 6.36f, 2.95f, 9.79f, 4.28f)
                verticalLineToRelative(39.38f)
                curveTo(39.49f, 175.67f, 28f, 163.59f, 28f, 152f)
                close()
                moveToRelative(200f, 0f)
                curveToRelative(0f, 11.59f, -11.49f, 23.67f, -32f, 32.24f)
                verticalLineTo(144.86f)
                curveToRelative(3.43f, -1.33f, 6.71f, -2.74f, 9.79f, -4.28f)
                curveToRelative(9.54f, -4.77f, 17.06f, -10.47f, 22.21f, -16.66f)
                close()
            }
        }.build()
        return _Coin!!
    }

@Suppress("ObjectPropertyName")
private var _Coin: ImageVector? = null
