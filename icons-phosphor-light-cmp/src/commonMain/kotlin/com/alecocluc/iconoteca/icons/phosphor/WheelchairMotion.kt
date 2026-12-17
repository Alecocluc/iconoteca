package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.WheelchairMotion: ImageVector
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
                moveTo(176f, 78f)
                arcToRelative(30f, 30f, 0f, true, false, -30f, -30f)
                arcTo(30f, 30f, 0f, false, false, 176f, 78f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(18f, 18f, 0f, true, true, -18f, 18f)
                arcTo(18f, 18f, 0f, false, true, 176f, 30f)
                close()
                moveTo(166f, 168f)
                arcToRelative(62f, 62f, 0f, true, true, -62f, -62f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                arcToRelative(50f, 50f, 0f, true, false, 50f, 50f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(38.64f, -35.8f)
                arcToRelative(6f, 6f, 0f, false, true, 1.24f, 5f)
                lineToRelative(-16f, 80f)
                arcTo(6f, 6f, 0f, false, true, 184f, 222f)
                arcToRelative(6.08f, 6.08f, 0f, false, true, -1.19f, -0.12f)
                arcToRelative(6f, 6f, 0f, false, true, -4.7f, -7.06f)
                lineTo(192.68f, 142f)
                horizontalLineTo(128f)
                arcToRelative(6f, 6f, 0f, false, true, -5.2f, -9f)
                lineToRelative(21.07f, -36.68f)
                arcToRelative(82.05f, 82.05f, 0f, false, false, -92.05f, 8.41f)
                arcToRelative(6f, 6f, 0f, true, true, -7.64f, -9.25f)
                arcToRelative(94f, 94f, 0f, false, true, 111.1f, -6.28f)
                arcToRelative(6f, 6f, 0f, false, true, 1.92f, 8f)
                lineTo(138.37f, 130f)
                horizontalLineTo(200f)
                arcTo(6f, 6f, 0f, false, true, 204.64f, 132.2f)
                close()
            }
        }.build()
        return _WheelchairMotion!!
    }

@Suppress("ObjectPropertyName")
private var _WheelchairMotion: ImageVector? = null
