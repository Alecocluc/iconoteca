package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.AirplaneTakeoff: ImageVector
    get() {
        if (_AirplaneTakeoff != null) {
            return _AirplaneTakeoff!!
        }
        _AirplaneTakeoff = ImageVector.Builder(
            name = "AirplaneTakeoff",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 216f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(24f)
                arcToRelative(12f, 12f, 0f, true, true, 0f, -24f)
                horizontalLineTo(168f)
                arcTo(12f, 12f, 0f, false, true, 180f, 216f)
                close()
                moveTo(251.79f, 89.88f)
                arcToRelative(12f, 12f, 0f, false, true, -5.64f, 8.1f)
                lineTo(98.75f, 186f)
                lineToRelative(-0.13f, 0.07f)
                arcToRelative(43.74f, 43.74f, 0f, false, true, -52.2f, -5.94f)
                lineToRelative(-0.19f, -0.18f)
                lineToRelative(-36f, -35.25f)
                arcTo(20f, 20f, 0f, false, true, 15.78f, 112f)
                lineToRelative(2.94f, -1.44f)
                arcToRelative(12f, 12f, 0f, false, true, 9.12f, -0.59f)
                lineToRelative(26.5f, 8.94f)
                lineToRelative(14.15f, -8.56f)
                lineTo(50.42f, 92.78f)
                arcToRelative(20f, 20f, 0f, false, true, 5.7f, -33.05f)
                lineToRelative(0.48f, -0.2f)
                lineToRelative(7.15f, -2.7f)
                arcToRelative(12f, 12f, 0f, false, true, 8.4f, 0f)
                lineTo(124.29f, 76f)
                lineToRelative(49.93f, -29.8f)
                arcToRelative(43.8f, 43.8f, 0f, false, true, 56.43f, 10f)
                arcToRelative(1.84f, 1.84f, 0f, false, true, 0.17f, 0.22f)
                lineTo(249.46f, 80.3f)
                arcTo(11.94f, 11.94f, 0f, false, true, 251.79f, 89.88f)
                close()
                moveToRelative(-29.61f, -5.54f)
                lineTo(212f, 71.29f)
                arcToRelative(19.89f, 19.89f, 0f, false, false, -25.54f, -4.48f)
                lineToRelative(-54.77f, 32.7f)
                arcToRelative(12f, 12f, 0f, false, true, -10.3f, 1f)
                lineToRelative(-46f, -16.94f)
                lineToRelative(21f, 20.4f)
                arcToRelative(12f, 12f, 0f, false, true, -2.15f, 18.87f)
                lineTo(62f, 142.29f)
                arcToRelative(12f, 12f, 0f, false, true, -10f, 1.1f)
                lineToRelative(-13.35f, -4.5f)
                lineToRelative(24.31f, 23.8f)
                arcToRelative(19.89f, 19.89f, 0f, false, false, 23.6f, 2.65f)
                close()
            }
        }.build()
        return _AirplaneTakeoff!!
    }

@Suppress("ObjectPropertyName")
private var _AirplaneTakeoff: ImageVector? = null
