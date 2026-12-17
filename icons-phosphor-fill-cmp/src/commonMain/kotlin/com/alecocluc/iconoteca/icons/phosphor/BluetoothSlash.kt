package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.BluetoothSlash: ImageVector
    get() {
        if (_BluetoothSlash != null) {
            return _BluetoothSlash!!
        }
        _BluetoothSlash = ImageVector.Builder(
            name = "BluetoothSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.38f, 221.92f)
                arcToRelative(8f, 8f, 0f, false, true, -11.3f, -0.54f)
                lineToRelative(-26.45f, -29.1f)
                lineTo(124.8f, 230.4f)
                arcToRelative(8f, 8f, 0f, false, true, -8.91f, 0.46f)
                arcToRelative(8.32f, 8.32f, 0f, false, true, -3.89f, -7.18f)
                verticalLineTo(144f)
                lineTo(60.8f, 182.4f)
                arcToRelative(8f, 8f, 0f, false, true, -11.16f, -1.55f)
                arcToRelative(8.27f, 8.27f, 0f, false, true, 1.8f, -11.43f)
                lineToRelative(61.48f, -46.11f)
                lineTo(42.08f, 45.38f)
                arcTo(8f, 8f, 0f, true, true, 53.92f, 34.62f)
                lineToRelative(160f, 176f)
                arcTo(8f, 8f, 0f, false, true, 213.38f, 221.92f)
                close()
                moveTo(144.55f, 110.53f)
                arcToRelative(8f, 8f, 0f, false, false, 10.72f, 1f)
                lineToRelative(33.35f, -25f)
                arcToRelative(8.31f, 8.31f, 0f, false, false, 3f, -4.08f)
                arcToRelative(8f, 8f, 0f, false, false, -2.82f, -8.85f)
                lineToRelative(-64f, -48f)
                arcToRelative(8f, 8f, 0f, false, false, -10f, 0.3f)
                arcTo(8.24f, 8.24f, 0f, false, false, 112f, 32.24f)
                verticalLineTo(71.63f)
                arcTo(8f, 8f, 0f, false, false, 114.08f, 77f)
                close()
            }
        }.build()
        return _BluetoothSlash!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothSlash: ImageVector? = null
