package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TwitterLogo: ImageVector
    get() {
        if (_TwitterLogo != null) {
            return _TwitterLogo!!
        }
        _TwitterLogo = ImageVector.Builder(
            name = "TwitterLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(251.09f, 67.41f)
                arcTo(12f, 12f, 0f, false, false, 240f, 60f)
                horizontalLineTo(211.82f)
                arcToRelative(52.73f, 52.73f, 0f, false, false, -43.67f, -24f)
                arcToRelative(50.85f, 50.85f, 0f, false, false, -36.6f, 14.85f)
                arcTo(51.87f, 51.87f, 0f, false, false, 116f, 88f)
                verticalLineToRelative(0.78f)
                curveToRelative(-36.83f, -11.57f, -66.38f, -40.9f, -66.7f, -41.23f)
                arcToRelative(12f, 12f, 0f, false, false, -20.47f, 7.38f)
                curveTo(22.52f, 125.1f, 53.48f, 162.72f, 70.89f, 178.05f)
                curveTo(56.4f, 192.83f, 36f, 200.68f, 35.8f, 200.76f)
                arcTo(12f, 12f, 0f, false, false, 30f, 218.66f)
                curveTo(32f, 221.55f, 43.44f, 236f, 80f, 236f)
                curveToRelative(72.25f, 0f, 132.7f, -55.26f, 139.6f, -126.63f)
                lineToRelative(28.88f, -28.88f)
                arcTo(12f, 12f, 0f, false, false, 251.09f, 67.41f)
                close()
                moveTo(199.52f, 95.52f)
                arcToRelative(11.93f, 11.93f, 0f, false, false, -3.49f, 7.72f)
                curveTo(192.14f, 164.23f, 141.18f, 212f, 80f, 212f)
                arcToRelative(90.78f, 90.78f, 0f, false, true, -12.49f, -0.79f)
                curveTo(78f, 204.55f, 89.72f, 195.07f, 98f, 182.66f)
                arcToRelative(12f, 12f, 0f, false, false, -3.9f, -17f)
                curveToRelative(-0.12f, -0.07f, -12.33f, -7.49f, -23.43f, -24.42f)
                reflectiveCurveToRelative(-17.26f, -37f, -18.46f, -59.78f)
                curveTo(69.37f, 94.4f, 96f, 110.79f, 126f, 115.84f)
                arcTo(12f, 12f, 0f, false, false, 140f, 104f)
                verticalLineTo(88f)
                arcToRelative(28f, 28f, 0f, false, true, 8.41f, -20.07f)
                arcTo(27.07f, 27.07f, 0f, false, true, 167.86f, 60f)
                arcToRelative(28.83f, 28.83f, 0f, false, true, 25.82f, 16.81f)
                arcToRelative(12f, 12f, 0f, false, false, 11f, 7.19f)
                horizontalLineTo(211f)
                close()
            }
        }.build()
        return _TwitterLogo!!
    }

@Suppress("ObjectPropertyName")
private var _TwitterLogo: ImageVector? = null
