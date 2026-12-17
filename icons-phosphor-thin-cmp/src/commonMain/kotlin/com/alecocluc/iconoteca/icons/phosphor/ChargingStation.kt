package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ChargingStation: ImageVector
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
                moveTo(131.31f, 125.76f)
                arcToRelative(4f, 4f, 0f, false, true, 0.4f, 3.73f)
                lineToRelative(-16f, 40f)
                arcTo(4f, 4f, 0f, false, true, 112f, 172f)
                arcToRelative(3.91f, 3.91f, 0f, false, true, -1.49f, -0.29f)
                arcToRelative(4f, 4f, 0f, false, true, -2.22f, -5.2f)
                lineTo(122.09f, 132f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, -3.71f, -5.49f)
                lineToRelative(16f, -40f)
                arcToRelative(4f, 4f, 0f, true, true, 7.42f, 3f)
                lineTo(101.91f, 124f)
                horizontalLineTo(128f)
                arcTo(4f, 4f, 0f, false, true, 131.31f, 125.76f)
                close()
                moveTo(244f, 86.63f)
                verticalLineTo(168f)
                arcToRelative(20f, 20f, 0f, false, true, -40f, 0f)
                verticalLineTo(128f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(172f)
                verticalLineToRelative(96f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(52f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, true, 72f, 36f)
                horizontalLineToRelative(80f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                verticalLineToRelative(52f)
                horizontalLineToRelative(20f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                verticalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(86.63f)
                arcToRelative(12f, 12f, 0f, false, false, -3.51f, -8.49f)
                lineTo(213.17f, 58.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineToRelative(19.31f, 19.32f)
                arcTo(19.85f, 19.85f, 0f, false, true, 244f, 86.63f)
                close()
                moveTo(164f, 212f)
                verticalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(72f)
                arcTo(12f, 12f, 0f, false, false, 60f, 56f)
                verticalLineTo(212f)
                close()
            }
        }.build()
        return _ChargingStation!!
    }

@Suppress("ObjectPropertyName")
private var _ChargingStation: ImageVector? = null
