package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PottedPlant: ImageVector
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
                moveTo(124.24f, 140.24f)
                horizontalLineToRelative(0f)
                lineToRelative(21.09f, -21.09f)
                arcToRelative(58f, 58f, 0f, false, false, 26.49f, 6.79f)
                arcTo(47.55f, 47.55f, 0f, false, false, 196.67f, 119f)
                curveToRelative(23.07f, -14f, 35.42f, -46.53f, 33f, -87.09f)
                arcToRelative(6f, 6f, 0f, false, false, -5.64f, -5.64f)
                curveToRelative(-40.56f, -2.38f, -73.12f, 10f, -87.09f, 33f)
                curveToRelative(-9.22f, 15.22f, -9.2f, 33.71f, -0.14f, 51.35f)
                lineTo(120f, 127.51f)
                lineToRelative(-14.64f, -14.63f)
                curveToRelative(6.32f, -13f, 6.15f, -26.6f, -0.67f, -37.86f)
                curveTo(94.21f, 57.72f, 70f, 48.44f, 39.85f, 50.21f)
                arcToRelative(6f, 6f, 0f, false, false, -5.64f, 5.64f)
                curveTo(32.44f, 86f, 41.72f, 110.2f, 59f, 120.69f)
                arcTo(36.23f, 36.23f, 0f, false, false, 78f, 126f)
                arcToRelative(43.4f, 43.4f, 0f, false, false, 18.93f, -4.6f)
                lineTo(111.51f, 136f)
                lineToRelative(-10f, 10f)
                horizontalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(67.18f)
                lineToRelative(13.57f, 61f)
                arcToRelative(13.91f, 13.91f, 0f, false, false, 13.67f, 11f)
                horizontalLineToRelative(67.17f)
                arcToRelative(13.91f, 13.91f, 0f, false, false, 13.66f, -11f)
                lineToRelative(13.57f, -61f)
                horizontalLineTo(200f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(118.48f)
                lineToRelative(5.76f, -5.76f)
                close()
                moveToRelative(23f, -74.7f)
                curveToRelative(11f, -18.22f, 37.24f, -28.33f, 70.72f, -27.5f)
                curveToRelative(0.83f, 33.47f, -9.28f, 59.68f, -27.5f, 70.72f)
                curveToRelative(-12.3f, 7.44f, -27.09f, 6.92f, -41.79f, -1.43f)
                curveTo(140.31f, 92.63f, 139.79f, 77.84f, 147.24f, 65.54f)
                close()
                moveToRelative(-53.66f, 44f)
                curveToRelative(-10f, 5.56f, -20f, 5.87f, -28.34f, 0.84f)
                curveTo(52.78f, 102.87f, 45.75f, 85f, 46f, 62f)
                curveToRelative(23f, -0.29f, 40.88f, 6.78f, 48.42f, 19.24f)
                curveTo(99.45f, 89.54f, 99.14f, 99.56f, 93.58f, 109.58f)
                close()
                moveTo(176.52f, 158f)
                lineToRelative(-13f, 58.43f)
                arcToRelative(2f, 2f, 0f, false, true, -1.95f, 1.57f)
                horizontalLineTo(94.42f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -1.57f)
                lineTo(79.48f, 158f)
                close()
            }
        }.build()
        return _PottedPlant!!
    }

@Suppress("ObjectPropertyName")
private var _PottedPlant: ImageVector? = null
