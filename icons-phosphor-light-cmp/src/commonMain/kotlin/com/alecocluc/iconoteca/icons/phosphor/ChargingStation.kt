package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ChargingStation: ImageVector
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
                moveTo(133f, 124.64f)
                arcToRelative(6f, 6f, 0f, false, true, 0.6f, 5.59f)
                lineToRelative(-16f, 40f)
                arcToRelative(6f, 6f, 0f, true, true, -11.14f, -4.46f)
                lineTo(119.14f, 134f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, -5.57f, -8.23f)
                lineToRelative(16f, -40f)
                arcToRelative(6f, 6f, 0f, false, true, 11.14f, 4.46f)
                lineTo(104.86f, 122f)
                horizontalLineTo(128f)
                arcTo(6f, 6f, 0f, false, true, 133f, 124.64f)
                close()
                moveToRelative(113f, -38f)
                verticalLineTo(168f)
                arcToRelative(22f, 22f, 0f, false, true, -44f, 0f)
                verticalLineTo(128f)
                arcToRelative(10f, 10f, 0f, false, false, -10f, -10f)
                horizontalLineTo(174f)
                verticalLineToRelative(92f)
                horizontalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(50f)
                verticalLineTo(56f)
                arcTo(22f, 22f, 0f, false, true, 72f, 34f)
                horizontalLineToRelative(80f)
                arcToRelative(22f, 22f, 0f, false, true, 22f, 22f)
                verticalLineToRelative(50f)
                horizontalLineToRelative(18f)
                arcToRelative(22f, 22f, 0f, false, true, 22f, 22f)
                verticalLineToRelative(40f)
                arcToRelative(10f, 10f, 0f, false, false, 20f, 0f)
                verticalLineTo(86.63f)
                arcToRelative(9.93f, 9.93f, 0f, false, false, -2.93f, -7.07f)
                lineTo(211.76f, 60.24f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineToRelative(19.32f, 19.31f)
                arcTo(21.88f, 21.88f, 0f, false, true, 246f, 86.63f)
                close()
                moveTo(162f, 210f)
                verticalLineTo(56f)
                arcToRelative(10f, 10f, 0f, false, false, -10f, -10f)
                horizontalLineTo(72f)
                arcTo(10f, 10f, 0f, false, false, 62f, 56f)
                verticalLineTo(210f)
                close()
            }
        }.build()
        return _ChargingStation!!
    }

@Suppress("ObjectPropertyName")
private var _ChargingStation: ImageVector? = null
