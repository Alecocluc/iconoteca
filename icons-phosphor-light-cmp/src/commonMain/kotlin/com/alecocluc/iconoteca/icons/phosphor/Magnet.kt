package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Magnet: ImageVector
    get() {
        if (_Magnet != null) {
            return _Magnet!!
        }
        _Magnet = ImageVector.Builder(
            name = "Magnet",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(205.56f, 51.65f)
                arcTo(85.5f, 85.5f, 0f, false, false, 144.6f, 26f)
                horizontalLineToRelative(-0.33f)
                arcTo(85.45f, 85.45f, 0f, false, false, 83.42f, 51.22f)
                lineTo(22f, 113.39f)
                arcToRelative(14f, 14f, 0f, false, false, 0.06f, 19.74f)
                lineToRelative(28.66f, 28.66f)
                arcToRelative(13.89f, 13.89f, 0f, false, false, 9.9f, 4.1f)
                horizontalLineToRelative(0.08f)
                arcToRelative(13.9f, 13.9f, 0f, false, false, 9.94f, -4.21f)
                lineToRelative(60.87f, -62.4f)
                arcTo(18.1f, 18.1f, 0f, false, true, 156.76f, 99f)
                arcToRelative(17.63f, 17.63f, 0f, false, true, 5.34f, 12.62f)
                arcToRelative(19f, 19f, 0f, false, true, -5.44f, 13.44f)
                lineTo(94.37f, 185.31f)
                arcToRelative(14f, 14f, 0f, false, false, -0.15f, 19.95f)
                lineToRelative(28.67f, 28.66f)
                arcToRelative(14.05f, 14.05f, 0f, false, false, 19.7f, 0.1f)
                lineToRelative(61.8f, -60.49f)
                curveTo(238.07f, 139.86f, 238.6f, 85.18f, 205.56f, 51.65f)
                close()
                moveTo(62.08f, 153.29f)
                arcToRelative(2f, 2f, 0f, false, true, -1.42f, 0.6f)
                arcToRelative(2.15f, 2.15f, 0f, false, true, -1.42f, -0.58f)
                lineTo(30.57f, 124.65f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.82f)
                lineTo(55.79f, 96.28f)
                lineToRelative(31.34f, 31.34f)
                close()
                moveToRelative(72.11f, 72.15f)
                arcToRelative(2f, 2f, 0f, false, true, -2.82f, 0f)
                lineToRelative(-28.66f, -28.66f)
                arcToRelative(2f, 2f, 0f, false, true, -0.59f, -1.43f)
                arcToRelative(2f, 2f, 0f, false, true, 0.6f, -1.41f)
                lineTo(128.51f, 169f)
                lineToRelative(31.34f, 31.33f)
                close()
                moveTo(196f, 165f)
                lineToRelative(-27.52f, 26.94f)
                lineToRelative(-31.29f, -31.29f)
                lineToRelative(27.9f, -27f)
                lineToRelative(0.07f, -0.08f)
                arcToRelative(30.93f, 30.93f, 0f, false, false, 9f, -22.06f)
                arcToRelative(29.47f, 29.47f, 0f, false, false, -9f, -21.15f)
                arcToRelative(30.17f, 30.17f, 0f, false, false, -42.08f, 0.46f)
                lineTo(95.51f, 119f)
                lineTo(64.22f, 87.74f)
                lineTo(91.94f, 59.68f)
                arcTo(73.47f, 73.47f, 0f, false, true, 144.27f, 38f)
                horizontalLineToRelative(0.28f)
                arcTo(73.52f, 73.52f, 0f, false, true, 197f, 60.08f)
                curveTo(225.44f, 88.92f, 224.94f, 136f, 196f, 165f)
                close()
            }
        }.build()
        return _Magnet!!
    }

@Suppress("ObjectPropertyName")
private var _Magnet: ImageVector? = null
