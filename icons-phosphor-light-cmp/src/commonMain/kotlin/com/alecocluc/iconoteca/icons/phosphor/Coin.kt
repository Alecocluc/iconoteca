package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Coin: ImageVector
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
                moveTo(206.68f, 65.63f)
                curveTo(186.23f, 55.41f, 159f, 50f, 128f, 50f)
                reflectiveCurveTo(69.77f, 55.41f, 49.32f, 65.63f)
                curveTo(29.41f, 75.58f, 18f, 89.57f, 18f, 104f)
                verticalLineToRelative(48f)
                curveToRelative(0f, 14.43f, 11.41f, 28.42f, 31.32f, 38.37f)
                curveTo(69.77f, 200.59f, 97f, 206f, 128f, 206f)
                reflectiveCurveToRelative(58.23f, -5.41f, 78.68f, -15.63f)
                curveTo(226.59f, 180.42f, 238f, 166.43f, 238f, 152f)
                verticalLineTo(104f)
                curveTo(238f, 89.57f, 226.59f, 75.58f, 206.68f, 65.63f)
                close()
                moveToRelative(-152f, 10.74f)
                curveTo(73.21f, 67.1f, 99.25f, 62f, 128f, 62f)
                reflectiveCurveToRelative(54.79f, 5.1f, 73.32f, 14.37f)
                curveTo(217f, 84.21f, 226f, 94.28f, 226f, 104f)
                reflectiveCurveToRelative(-9f, 19.79f, -24.68f, 27.63f)
                curveTo(182.79f, 140.9f, 156.75f, 146f, 128f, 146f)
                reflectiveCurveToRelative(-54.79f, -5.1f, -73.32f, -14.37f)
                curveTo(39f, 123.79f, 30f, 113.72f, 30f, 104f)
                reflectiveCurveTo(39f, 84.21f, 54.68f, 76.37f)
                close()
                moveTo(122f, 157.93f)
                verticalLineToRelative(36f)
                curveToRelative(-19.24f, -0.48f, -37.07f, -3.28f, -52f, -8.11f)
                verticalLineToRelative(-35.4f)
                curveTo(85.27f, 154.93f, 102.85f, 157.49f, 122f, 157.93f)
                close()
                moveToRelative(12f, 0f)
                curveToRelative(19.15f, -0.44f, 36.73f, -3f, 52f, -7.52f)
                verticalLineToRelative(35.4f)
                curveToRelative(-14.93f, 4.83f, -32.76f, 7.63f, -52f, 8.11f)
                close()
                moveTo(30f, 152f)
                verticalLineTo(129f)
                arcToRelative(76f, 76f, 0f, false, false, 19.32f, 13.36f)
                quadToRelative(4.16f, 2.07f, 8.68f, 3.88f)
                verticalLineToRelative(35f)
                curveToRelative(-1.13f, -0.52f, -2.24f, -1f, -3.32f, -1.58f)
                curveTo(39f, 171.79f, 30f, 161.72f, 30f, 152f)
                close()
                moveToRelative(171.32f, 27.63f)
                curveToRelative(-1.08f, 0.54f, -2.19f, 1.06f, -3.32f, 1.58f)
                verticalLineToRelative(-35f)
                quadToRelative(4.51f, -1.81f, 8.68f, -3.88f)
                arcTo(76f, 76f, 0f, false, false, 226f, 129f)
                verticalLineToRelative(23f)
                curveTo(226f, 161.72f, 217f, 171.79f, 201.32f, 179.63f)
                close()
            }
        }.build()
        return _Coin!!
    }

@Suppress("ObjectPropertyName")
private var _Coin: ImageVector? = null
