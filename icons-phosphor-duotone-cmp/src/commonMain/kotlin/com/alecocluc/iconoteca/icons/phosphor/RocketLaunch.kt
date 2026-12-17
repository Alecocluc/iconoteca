package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.RocketLaunch: ImageVector
    get() {
        if (_RocketLaunch != null) {
            return _RocketLaunch!!
        }
        _RocketLaunch = ImageVector.Builder(
            name = "RocketLaunch",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(72f, 160f)
                lineToRelative(24f, 24f)
                reflectiveCurveToRelative(-8f, 32f, -56f, 32f)
                curveTo(40f, 168f, 72f, 160f, 72f, 160f)
                close()
                moveToRelative(64f, -88f)
                horizontalLineTo(74.35f)
                arcToRelative(8f, 8f, 0f, false, false, -5.65f, 2.34f)
                lineTo(34.35f, 108.69f)
                arcToRelative(8f, 8f, 0f, false, false, 4.53f, 13.57f)
                lineTo(80f, 128f)
                close()
                moveToRelative(-8f, 104f)
                lineToRelative(5.74f, 41.12f)
                arcToRelative(8f, 8f, 0f, false, false, 13.57f, 4.53f)
                lineToRelative(34.35f, -34.35f)
                arcToRelative(8f, 8f, 0f, false, false, 2.34f, -5.65f)
                verticalLineTo(120f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(103.77f, 185.94f)
                curveTo(103.38f, 187.49f, 93.63f, 224f, 40f, 224f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                curveToRelative(0f, -53.63f, 36.51f, -63.38f, 38.06f, -63.77f)
                arcToRelative(8f, 8f, 0f, false, true, 3.88f, 15.53f)
                curveToRelative(-0.9f, 0.25f, -22.42f, 6.54f, -25.56f, 39.86f)
                curveTo(81.7f, 204.48f, 88f, 183f, 88.26f, 182f)
                arcToRelative(8f, 8f, 0f, false, true, 15.51f, 4f)
                close()
                moveToRelative(93f, -67.4f)
                lineTo(192f, 123.31f)
                verticalLineToRelative(58.33f)
                arcTo(15.91f, 15.91f, 0f, false, true, 187.32f, 193f)
                lineTo(153f, 227.3f)
                arcTo(15.91f, 15.91f, 0f, false, true, 141.7f, 232f)
                arcToRelative(16.11f, 16.11f, 0f, false, true, -5.1f, -0.83f)
                arcToRelative(15.94f, 15.94f, 0f, false, true, -10.78f, -12.92f)
                lineToRelative(-5.37f, -38.49f)
                lineTo(76.24f, 135.55f)
                lineToRelative(-38.47f, -5.37f)
                arcTo(16f, 16f, 0f, false, true, 28.7f, 103f)
                lineTo(63f, 68.68f)
                arcTo(15.91f, 15.91f, 0f, false, true, 74.36f, 64f)
                horizontalLineToRelative(58.33f)
                lineToRelative(4.77f, -4.77f)
                curveToRelative(26.68f, -26.67f, 58.83f, -27.82f, 71.41f, -27.07f)
                arcToRelative(16f, 16f, 0f, false, true, 15f, 15f)
                curveTo(224.6f, 59.71f, 223.45f, 91.86f, 196.78f, 118.54f)
                close()
                moveTo(40f, 114.34f)
                lineToRelative(37.15f, 5.18f)
                lineTo(116.69f, 80f)
                horizontalLineTo(74.36f)
                close()
                moveTo(91.32f, 128f)
                lineTo(128f, 164.68f)
                lineToRelative(57.45f, -57.45f)
                arcToRelative(76.46f, 76.46f, 0f, false, false, 22.42f, -59.16f)
                arcToRelative(76.64f, 76.64f, 0f, false, false, -59.11f, 22.47f)
                close()
                moveTo(176f, 139.31f)
                lineToRelative(-39.53f, 39.53f)
                lineTo(141.67f, 216f)
                lineTo(176f, 181.64f)
                close()
            }
        }.build()
        return _RocketLaunch!!
    }

@Suppress("ObjectPropertyName")
private var _RocketLaunch: ImageVector? = null
