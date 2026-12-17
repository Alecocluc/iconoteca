package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ChargingStation: ImageVector
    get() {
        if (_ChargingStation != null) {
            return _ChargingStation!!
        }
        _ChargingStation = ImageVector.Builder(
            name = "ChargingStation",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(137.94f, 121.27f)
                arcToRelative(12f, 12f, 0f, false, true, 1.2f, 11.19f)
                lineToRelative(-16f, 40f)
                arcTo(12f, 12f, 0f, false, true, 112f, 180f)
                arcToRelative(11.86f, 11.86f, 0f, false, true, -4.46f, -0.86f)
                arcToRelative(12f, 12f, 0f, false, true, -6.68f, -15.6f)
                lineTo(110.28f, 140f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, -11.14f, -16.46f)
                lineToRelative(16f, -40f)
                arcToRelative(12f, 12f, 0f, false, true, 22.28f, 8.92f)
                lineTo(113.72f, 116f)
                horizontalLineTo(128f)
                arcTo(12f, 12f, 0f, false, true, 137.94f, 121.27f)
                close()
                moveTo(256f, 86.63f)
                verticalLineTo(166f)
                arcToRelative(30f, 30f, 0f, false, true, -60f, 0f)
                verticalLineTo(128f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(180f)
                verticalLineToRelative(80f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(44f)
                verticalLineTo(56f)
                arcTo(28f, 28f, 0f, false, true, 72f, 28f)
                horizontalLineToRelative(80f)
                arcToRelative(28f, 28f, 0f, false, true, 28f, 28f)
                verticalLineToRelative(44f)
                horizontalLineToRelative(12f)
                arcToRelative(28f, 28f, 0f, false, true, 28f, 28f)
                verticalLineToRelative(38f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(86.63f)
                arcToRelative(4f, 4f, 0f, false, false, -1.17f, -2.83f)
                lineTo(211.51f, 64.49f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(247.8f, 66.83f)
                arcTo(27.81f, 27.81f, 0f, false, true, 256f, 86.63f)
                close()
                moveTo(156f, 204f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(204f)
                close()
            }
        }.build()
        return _ChargingStation!!
    }

@Suppress("ObjectPropertyName")
private var _ChargingStation: ImageVector? = null
