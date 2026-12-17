package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.BluetoothX: ImageVector
    get() {
        if (_BluetoothX != null) {
            return _BluetoothX!!
        }
        _BluetoothX = ImageVector.Builder(
            name = "BluetoothX",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(120f, 128f)
                lineToRelative(64f, 48f)
                lineToRelative(-64f, 48f)
                close()
                moveToRelative(0f, -96f)
                verticalLineToRelative(96f)
                lineToRelative(55.47f, -41.6f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -12.8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188.8f, 169.6f)
                lineTo(133.33f, 128f)
                lineToRelative(23.47f, -17.6f)
                arcToRelative(8f, 8f, 0f, false, false, -9.6f, -12.8f)
                lineTo(128f, 112f)
                verticalLineTo(48f)
                lineToRelative(19.2f, 14.4f)
                arcToRelative(8f, 8f, 0f, true, false, 9.6f, -12.8f)
                lineToRelative(-32f, -24f)
                arcTo(8f, 8f, 0f, false, false, 112f, 32f)
                verticalLineToRelative(80f)
                lineTo(60.8f, 73.6f)
                arcToRelative(8f, 8f, 0f, false, false, -9.6f, 12.8f)
                lineTo(106.67f, 128f)
                lineTo(51.2f, 169.6f)
                arcToRelative(8f, 8f, 0f, true, false, 9.6f, 12.8f)
                lineTo(112f, 144f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 12.8f, 6.4f)
                lineToRelative(64f, -48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -12.8f)
                close()
                moveTo(128f, 208f)
                verticalLineTo(144f)
                lineToRelative(42.67f, 32f)
                close()
                moveTo(237.66f, 98.34f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(208f, 91.31f)
                lineToRelative(-18.34f, 18.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(196.69f, 80f)
                lineTo(178.34f, 61.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(208f, 68.69f)
                lineToRelative(18.34f, -18.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineTo(219.31f, 80f)
                close()
            }
        }.build()
        return _BluetoothX!!
    }

@Suppress("ObjectPropertyName")
private var _BluetoothX: ImageVector? = null
