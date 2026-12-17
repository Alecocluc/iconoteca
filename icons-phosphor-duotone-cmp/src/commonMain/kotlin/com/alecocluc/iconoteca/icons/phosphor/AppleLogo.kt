package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.AppleLogo: ImageVector
    get() {
        if (_AppleLogo != null) {
            return _AppleLogo!!
        }
        _AppleLogo = ImageVector.Builder(
            name = "AppleLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 73.52f)
                close()
                moveToRelative(0f, 99.26f)
                curveToRelative(-16.79f, -11.53f, -24f, -30.87f, -24f, -52.78f)
                curveToRelative(0f, -18.3f, 11.68f, -34.81f, 24f, -46.48f)
                curveTo(204.53f, 62.66f, 185f, 56f, 168f, 56f)
                arcToRelative(63.72f, 63.72f, 0f, false, false, -40f, 14f)
                horizontalLineToRelative(0f)
                arcTo(63.71f, 63.71f, 0f, false, false, 88.88f, 56f)
                curveTo(52f, 55.5f, 23.06f, 86.3f, 24f, 123.19f)
                arcToRelative(119.62f, 119.62f, 0f, false, false, 37.65f, 84.12f)
                arcTo(32f, 32f, 0f, false, false, 83.6f, 216f)
                horizontalLineToRelative(87.7f)
                arcToRelative(31.75f, 31.75f, 0f, false, false, 23.26f, -10f)
                curveToRelative(15.85f, -17f, 21.44f, -33.2f, 21.44f, -33.2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(223.3f, 169.59f)
                arcToRelative(8.07f, 8.07f, 0f, false, false, -2.8f, -3.4f)
                curveTo(203.53f, 154.53f, 200f, 134.64f, 200f, 120f)
                curveToRelative(0f, -17.67f, 13.47f, -33.06f, 21.5f, -40.67f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -11.62f)
                curveTo(208.82f, 55.74f, 187.82f, 48f, 168f, 48f)
                arcToRelative(72.23f, 72.23f, 0f, false, false, -40f, 12.13f)
                arcToRelative(71.56f, 71.56f, 0f, false, false, -90.71f, 9.09f)
                arcTo(74.63f, 74.63f, 0f, false, false, 16f, 123.4f)
                arcToRelative(127f, 127f, 0f, false, false, 40.14f, 89.73f)
                arcTo(39.8f, 39.8f, 0f, false, false, 83.59f, 224f)
                horizontalLineToRelative(87.68f)
                arcToRelative(39.84f, 39.84f, 0f, false, false, 29.12f, -12.57f)
                arcToRelative(125f, 125f, 0f, false, false, 17.82f, -24.6f)
                curveTo(225.23f, 174f, 224.33f, 172f, 223.3f, 169.59f)
                close()
                moveToRelative(-34.63f, 30.94f)
                arcToRelative(23.76f, 23.76f, 0f, false, true, -17.4f, 7.47f)
                horizontalLineTo(83.59f)
                arcToRelative(23.82f, 23.82f, 0f, false, true, -16.44f, -6.51f)
                arcTo(111.14f, 111.14f, 0f, false, true, 32f, 123f)
                arcTo(58.5f, 58.5f, 0f, false, true, 48.65f, 80.47f)
                arcTo(54.81f, 54.81f, 0f, false, true, 88f, 64f)
                horizontalLineToRelative(0.78f)
                arcTo(55.45f, 55.45f, 0f, false, true, 123f, 76.28f)
                arcToRelative(8f, 8f, 0f, false, false, 10f, 0f)
                arcTo(55.39f, 55.39f, 0f, false, true, 168f, 64f)
                arcToRelative(70.64f, 70.64f, 0f, false, true, 36f, 10.35f)
                curveToRelative(-13f, 14.52f, -20f, 30.47f, -20f, 45.65f)
                curveToRelative(0f, 23.77f, 7.64f, 42.73f, 22.18f, 55.3f)
                arcTo(105.52f, 105.52f, 0f, false, true, 188.67f, 200.53f)
                close()
                moveTo(128.23f, 30f)
                arcTo(40f, 40f, 0f, false, true, 167f, 0f)
                horizontalLineToRelative(1f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineToRelative(-1f)
                arcToRelative(24f, 24f, 0f, false, false, -23.24f, 18f)
                arcToRelative(8f, 8f, 0f, true, true, -15.5f, -4f)
                close()
            }
        }.build()
        return _AppleLogo!!
    }

@Suppress("ObjectPropertyName")
private var _AppleLogo: ImageVector? = null
