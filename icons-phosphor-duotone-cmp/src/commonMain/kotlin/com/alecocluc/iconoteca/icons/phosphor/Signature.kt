package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Signature: ImageVector
    get() {
        if (_Signature != null) {
            return _Signature!!
        }
        _Signature = ImageVector.Builder(
            name = "Signature",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(67.41f, 142.56f)
                curveTo(35.71f, 129.52f, 45.41f, 32.07f, 78f, 32f)
                curveTo(111.82f, 32.05f, 92f, 90.26f, 67.41f, 142.56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 168f)
                horizontalLineTo(63.86f)
                curveToRelative(2.66f, -5.24f, 5.33f, -10.63f, 8f, -16.11f)
                curveToRelative(14.94f, 1.65f, 32.62f, -8.8f, 52.74f, -31.22f)
                curveToRelative(0.6f, 1.66f, 1.27f, 3.37f, 2f, 5.1f)
                curveToRelative(6.51f, 15.25f, 14.91f, 23.94f, 25f, 25.85f)
                curveToRelative(10.34f, 2f, 20.58f, -3.23f, 31.08f, -15.82f)
                curveTo(189.5f, 143.87f, 203.5f, 152f, 232f, 152f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                curveToRelative(-30.63f, 0f, -39.55f, -10.59f, -40f, -16.22f)
                arcToRelative(8f, 8f, 0f, false, false, -15.51f, -2.54f)
                curveToRelative(-12.17f, 18.25f, -19.38f, 19.14f, -22f, 18.66f)
                curveToRelative(-8.33f, -1.57f, -16.08f, -20.93f, -18.69f, -33.51f)
                arcTo(8f, 8f, 0f, false, false, 121f, 100.16f)
                curveToRelative(-19.8f, 24.62f, -33.08f, 33f, -41.41f, 35.14f)
                curveToRelative(8.49f, -18.88f, 14.83f, -35.45f, 18.89f, -49.4f)
                curveToRelative(6.82f, -23.44f, 7.32f, -39.83f, 1.51f, -50.1f)
                curveToRelative(-3f, -5.36f, -9.29f, -11.75f, -21.91f, -11.8f)
                horizontalLineToRelative(-0.25f)
                curveToRelative(-16f, 0.11f, -28.6f, 15.3f, -34.62f, 41.7f)
                curveToRelative(-3.59f, 15.71f, -4.18f, 33.19f, -1.63f, 48f)
                reflectiveCurveToRelative(7.86f, 25.51f, 15.55f, 31.89f)
                curveToRelative(-3.72f, 7.73f, -7.53f, 15.28f, -11.23f, 22.43f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(37.41f)
                curveToRelative(-11.32f, 21f, -20.12f, 35.64f, -20.26f, 35.88f)
                arcToRelative(8f, 8f, 0f, true, false, 13.71f, 8.24f)
                curveToRelative(0.15f, -0.26f, 11.27f, -18.79f, 24.7f, -44.12f)
                horizontalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(-40f, -48f)
                verticalLineToRelative(-0.21f)
                arcTo(1.11f, 1.11f, 0f, false, true, 192f, 120f)
                close()
                moveTo(58.79f, 69.26f)
                curveTo(62.78f, 51.78f, 70.48f, 40f, 78f, 40f)
                curveTo(83.25f, 40f, 85f, 41.86f, 86f, 43.67f)
                curveToRelative(3f, 5.33f, 6.52f, 24.19f, -21.65f, 86.37f)
                curveTo(56.16f, 118.75f, 53.37f, 93f, 58.79f, 69.26f)
                close()
            }
        }.build()
        return _Signature!!
    }

@Suppress("ObjectPropertyName")
private var _Signature: ImageVector? = null
