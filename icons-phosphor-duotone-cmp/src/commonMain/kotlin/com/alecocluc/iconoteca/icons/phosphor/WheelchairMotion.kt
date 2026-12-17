package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.WheelchairMotion: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 48f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 200f, 48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 80f)
                arcToRelative(32f, 32f, 0f, true, false, -32f, -32f)
                arcTo(32f, 32f, 0f, false, false, 176f, 80f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 176f, 32f)
                close()
                moveToRelative(-8f, 136f)
                arcToRelative(64f, 64f, 0f, true, true, -64f, -64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                arcToRelative(48f, 48f, 0f, true, false, 48f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(38.19f, -37.07f)
                arcToRelative(8f, 8f, 0f, false, true, 1.65f, 6.64f)
                lineToRelative(-16f, 80f)
                arcTo(8f, 8f, 0f, false, true, 184f, 224f)
                arcToRelative(7.77f, 7.77f, 0f, false, true, -1.58f, -0.16f)
                arcToRelative(8f, 8f, 0f, false, true, -6.27f, -9.41f)
                lineTo(190.24f, 144f)
                horizontalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, true, -6.94f, -12f)
                lineToRelative(20.06f, -34.9f)
                arcToRelative(80.09f, 80.09f, 0f, false, false, -88f, 9.17f)
                arcTo(8f, 8f, 0f, true, true, 42.91f, 94f)
                arcToRelative(96f, 96f, 0f, false, true, 113.46f, -6.42f)
                arcToRelative(8f, 8f, 0f, false, true, 2.57f, 10.69f)
                lineTo(141.82f, 128f)
                horizontalLineTo(200f)
                arcTo(8f, 8f, 0f, false, true, 206.19f, 130.93f)
                close()
            }
        }.build()
        return _WheelchairMotion!!
    }

@Suppress("ObjectPropertyName")
private var _WheelchairMotion: ImageVector? = null
