package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PottedPlant: ImageVector
    get() {
        if (_PottedPlant != null) {
            return _PottedPlant!!
        }
        _PottedPlant = ImageVector.Builder(
            name = "PottedPlant",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(122.83f, 138.83f)
                horizontalLineToRelative(0f)
                lineTo(145f, 116.7f)
                curveToRelative(9f, 4.89f, 18.06f, 7.35f, 26.81f, 7.35f)
                arcToRelative(45.57f, 45.57f, 0f, false, false, 23.87f, -6.74f)
                curveToRelative(22.42f, -13.58f, 34.41f, -45.45f, 32.07f, -85.26f)
                arcTo(4f, 4f, 0f, false, false, 224f, 28.29f)
                curveToRelative(-39.81f, -2.35f, -71.68f, 9.65f, -85.26f, 32.07f)
                curveToRelative(-9.21f, 15.2f, -9f, 33.09f, 0.61f, 50.68f)
                lineTo(120f, 130.34f)
                lineToRelative(-17.06f, -17.06f)
                curveToRelative(6.66f, -12.78f, 6.71f, -26.2f, 0f, -37.22f)
                curveTo(92.89f, 59.4f, 69.33f, 50.49f, 40f, 52.21f)
                arcTo(4f, 4f, 0f, false, false, 36.21f, 56f)
                curveToRelative(-1.73f, 29.36f, 7.19f, 52.92f, 23.85f, 63f)
                arcTo(34.29f, 34.29f, 0f, false, false, 78f, 124f)
                arcToRelative(42f, 42f, 0f, false, false, 19.34f, -5f)
                lineToRelative(17f, 17.06f)
                lineToRelative(-12f, 12f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(68.79f)
                lineTo(82.7f, 218.6f)
                arcTo(11.93f, 11.93f, 0f, false, false, 94.42f, 228f)
                horizontalLineToRelative(67.17f)
                arcToRelative(11.93f, 11.93f, 0f, false, false, 11.71f, -9.4f)
                lineTo(187.21f, 156f)
                horizontalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(113.66f)
                lineToRelative(9.17f, -9.17f)
                close()
                moveToRelative(22.7f, -74.32f)
                curveTo(157.15f, 45.31f, 184.8f, 34.8f, 219.9f, 36.1f)
                curveToRelative(1.29f, 35.1f, -9.21f, 62.74f, -28.41f, 74.37f)
                curveToRelative(-13.08f, 7.92f, -28.77f, 7.32f, -44.29f, -1.68f)
                curveTo(138.21f, 93.28f, 137.61f, 77.59f, 145.53f, 64.51f)
                close()
                moveTo(95.05f, 111.05f)
                curveToRelative(-10.84f, 6.19f, -21.76f, 6.59f, -30.84f, 1.08f)
                curveTo(50.78f, 104f, 43.35f, 84.68f, 44f, 60f)
                curveToRelative(24.64f, -0.69f, 44f, 6.74f, 52.1f, 20.17f)
                curveTo(101.64f, 89.29f, 101.24f, 100.21f, 95.05f, 111.05f)
                close()
                moveToRelative(84f, 45f)
                lineToRelative(-13.53f, 60.87f)
                arcToRelative(4f, 4f, 0f, false, true, -3.9f, 3.13f)
                horizontalLineTo(94.42f)
                arcToRelative(4f, 4f, 0f, false, true, -3.91f, -3.13f)
                lineTo(77f, 156f)
                close()
            }
        }.build()
        return _PottedPlant!!
    }

@Suppress("ObjectPropertyName")
private var _PottedPlant: ImageVector? = null
