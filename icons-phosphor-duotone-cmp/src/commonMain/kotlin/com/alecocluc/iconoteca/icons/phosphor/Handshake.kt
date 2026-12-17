package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Handshake: ImageVector
    get() {
        if (_Handshake != null) {
            return _Handshake!!
        }
        _Handshake = ImageVector.Builder(
            name = "Handshake",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 152f)
                lineToRelative(-40f, 40f)
                lineTo(96f, 176f)
                lineTo(40f, 136f)
                lineTo(72f, 72f)
                lineToRelative(56f, -16f)
                lineToRelative(56f, 16f)
                horizontalLineTo(144f)
                lineTo(98.34f, 116.29f)
                arcToRelative(8f, 8f, 0f, false, false, 1.38f, 12.42f)
                curveTo(117.23f, 139.9f, 141f, 139.13f, 160f, 120f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(119.76f, 217.94f)
                arcTo(8f, 8f, 0f, false, true, 112f, 224f)
                arcToRelative(8.13f, 8.13f, 0f, false, true, -2f, -0.24f)
                lineToRelative(-32f, -8f)
                arcToRelative(8f, 8f, 0f, false, true, -2.5f, -1.11f)
                lineToRelative(-24f, -16f)
                arcToRelative(8f, 8f, 0f, true, true, 8.88f, -13.31f)
                lineToRelative(22.84f, 15.23f)
                lineToRelative(30.66f, 7.67f)
                arcTo(8f, 8f, 0f, false, true, 119.76f, 217.94f)
                close()
                moveToRelative(132.69f, -96.46f)
                arcToRelative(15.89f, 15.89f, 0f, false, true, -8f, 9.25f)
                lineToRelative(-23.68f, 11.84f)
                lineToRelative(-55.08f, 55.09f)
                arcToRelative(8f, 8f, 0f, false, true, -7.6f, 2.1f)
                lineToRelative(-64f, -16f)
                arcToRelative(8.06f, 8.06f, 0f, false, true, -2.71f, -1.25f)
                lineTo(35.86f, 142.87f)
                lineTo(11.58f, 130.73f)
                arcToRelative(16f, 16f, 0f, false, true, -7.16f, -21.46f)
                lineTo(29.27f, 59.58f)
                horizontalLineToRelative(0f)
                arcToRelative(16f, 16f, 0f, false, true, 21.46f, -7.16f)
                lineToRelative(22.06f, 11f)
                lineToRelative(53f, -15.14f)
                arcToRelative(8f, 8f, 0f, false, true, 4.4f, 0f)
                lineToRelative(53f, 15.14f)
                lineToRelative(22.06f, -11f)
                arcToRelative(16f, 16f, 0f, false, true, 21.46f, 7.16f)
                lineToRelative(24.85f, 49.69f)
                arcTo(15.9f, 15.9f, 0f, false, true, 252.45f, 121.48f)
                close()
                moveToRelative(-46.18f, 12.94f)
                lineTo(179.06f, 80f)
                horizontalLineTo(147.24f)
                lineTo(104f, 122f)
                curveToRelative(12.66f, 8.09f, 32.51f, 10.32f, 50.32f, -7.63f)
                arcToRelative(8f, 8f, 0f, false, true, 10.68f, -0.61f)
                lineToRelative(34.41f, 27.57f)
                close()
                moveToRelative(-187.54f, -18f)
                lineToRelative(17.69f, 8.85f)
                lineTo(61.27f, 75.58f)
                lineTo(43.58f, 66.73f)
                close()
                moveTo(188f, 152.66f)
                lineToRelative(-27.71f, -22.19f)
                curveToRelative(-19.54f, 16f, -44.35f, 18.11f, -64.91f, 5f)
                arcToRelative(16f, 16f, 0f, false, true, -2.72f, -24.82f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, 0.08f, -0.08f)
                lineTo(137.6f, 67.06f)
                lineTo(128f, 64.32f)
                lineTo(77.58f, 78.73f)
                lineTo(50.21f, 133.46f)
                lineToRelative(49.2f, 35.15f)
                lineToRelative(58.14f, 14.53f)
                close()
                moveToRelative(49.24f, -36.24f)
                lineTo(212.42f, 66.73f)
                lineToRelative(-17.69f, 8.85f)
                lineToRelative(24.85f, 49.69f)
                close()
            }
        }.build()
        return _Handshake!!
    }

@Suppress("ObjectPropertyName")
private var _Handshake: ImageVector? = null
