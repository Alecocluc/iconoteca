package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Plant: ImageVector
    get() {
        if (_Plant != null) {
            return _Plant!!
        }
        _Plant = ImageVector.Builder(
            name = "Plant",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(247.63f, 39.89f)
                arcToRelative(8f, 8f, 0f, false, false, -7.52f, -7.52f)
                curveToRelative(-51.76f, -3f, -93.32f, 12.74f, -111.18f, 42.22f)
                curveToRelative(-11.8f, 19.49f, -11.78f, 43.16f, -0.16f, 65.74f)
                arcToRelative(71.34f, 71.34f, 0f, false, false, -14.17f, 27f)
                lineTo(98.33f, 151f)
                curveToRelative(7.82f, -16.33f, 7.52f, -33.35f, -1f, -47.49f)
                curveToRelative(-13.2f, -21.79f, -43.67f, -33.47f, -81.5f, -31.25f)
                arcToRelative(8f, 8f, 0f, false, false, -7.52f, 7.52f)
                curveToRelative(-2.23f, 37.83f, 9.46f, 68.3f, 31.25f, 81.5f)
                arcTo(45.82f, 45.82f, 0f, false, false, 63.44f, 168f)
                arcTo(54.58f, 54.58f, 0f, false, false, 87f, 162.33f)
                lineToRelative(25f, 25f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(186.51f)
                arcToRelative(55.61f, 55.61f, 0f, false, true, 12.27f, -35f)
                arcToRelative(73.91f, 73.91f, 0f, false, false, 33.31f, 8.4f)
                arcToRelative(60.9f, 60.9f, 0f, false, false, 31.83f, -8.86f)
                curveTo(234.89f, 133.21f, 250.67f, 91.65f, 247.63f, 39.89f)
                close()
                moveTo(47.81f, 147.6f)
                curveTo(32.47f, 138.31f, 23.79f, 116.32f, 24f, 88f)
                curveToRelative(28.32f, -0.24f, 50.31f, 8.47f, 59.6f, 23.81f)
                curveToRelative(4.85f, 8f, 5.64f, 17.33f, 2.46f, 26.94f)
                lineTo(61.65f, 114.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.31f, 11.31f)
                lineToRelative(24.41f, 24.41f)
                curveTo(65.14f, 153.24f, 55.82f, 152.45f, 47.81f, 147.6f)
                close()
                moveToRelative(149.31f, -10.22f)
                curveToRelative(-13.4f, 8.11f, -29.15f, 8.73f, -45.15f, 2f)
                lineToRelative(53.69f, -53.7f)
                arcToRelative(8f, 8f, 0f, false, false, -11.31f, -11.31f)
                lineTo(140.65f, 128f)
                curveToRelative(-6.76f, -16f, -6.15f, -31.76f, 2f, -45.15f)
                curveToRelative(13.94f, -23f, 47f, -35.82f, 89.33f, -34.83f)
                curveTo(232.94f, 90.34f, 220.14f, 123.44f, 197.12f, 137.38f)
                close()
            }
        }.build()
        return _Plant!!
    }

@Suppress("ObjectPropertyName")
private var _Plant: ImageVector? = null
