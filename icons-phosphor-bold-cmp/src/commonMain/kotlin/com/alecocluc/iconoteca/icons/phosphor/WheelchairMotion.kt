package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.WheelchairMotion: ImageVector
    get() {
        if (_WheelchairMotion != null) {
            return _WheelchairMotion!!
        }
        _WheelchairMotion = ImageVector.Builder(
            name = "WheelchairMotion",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 84f)
                arcToRelative(36f, 36f, 0f, true, false, -36f, -36f)
                arcTo(36f, 36f, 0f, false, false, 176f, 84f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 176f, 36f)
                close()
                moveToRelative(29.28f, 96.39f)
                arcToRelative(12f, 12f, 0f, false, true, 2.49f, 10f)
                lineToRelative(-16f, 80f)
                arcTo(12f, 12f, 0f, false, true, 180f, 232f)
                arcToRelative(11.87f, 11.87f, 0f, false, true, -2.36f, -0.23f)
                arcToRelative(12f, 12f, 0f, false, true, -9.42f, -14.12f)
                lineTo(181.36f, 152f)
                horizontalLineTo(124f)
                arcToRelative(12f, 12f, 0f, false, true, -10.4f, -18f)
                lineToRelative(17.92f, -31.2f)
                arcToRelative(76.1f, 76.1f, 0f, false, false, -79.88f, 10.55f)
                arcTo(12f, 12f, 0f, false, true, 36.36f, 94.86f)
                arcToRelative(100f, 100f, 0f, false, true, 118.19f, -6.68f)
                arcToRelative(12f, 12f, 0f, false, true, 3.85f, 16f)
                lineTo(144.74f, 128f)
                horizontalLineTo(196f)
                arcTo(12f, 12f, 0f, false, true, 205.28f, 132.39f)
                close()
                moveToRelative(-41.47f, 44.52f)
                arcToRelative(64f, 64f, 0f, true, true, -73.64f, -68.16f)
                arcToRelative(12f, 12f, 0f, false, true, 3.66f, 23.72f)
                arcToRelative(40f, 40f, 0f, true, false, 46.05f, 42.62f)
                arcToRelative(12f, 12f, 0f, true, true, 23.93f, 1.82f)
                close()
            }
        }.build()
        return _WheelchairMotion!!
    }

@Suppress("ObjectPropertyName")
private var _WheelchairMotion: ImageVector? = null
