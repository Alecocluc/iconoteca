package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.WheelchairMotion: ImageVector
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
                moveTo(144f, 48f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, 32f)
                arcTo(32f, 32f, 0f, false, true, 144f, 48f)
                close()
                moveToRelative(16f, 112f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                arcToRelative(48f, 48f, 0f, true, true, -48f, -48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                arcToRelative(64f, 64f, 0f, true, false, 64f, 64f)
                arcTo(8f, 8f, 0f, false, false, 160f, 160f)
                close()
                moveToRelative(40f, -32f)
                horizontalLineTo(141.82f)
                lineToRelative(17.12f, -29.78f)
                arcToRelative(8f, 8f, 0f, false, false, -2.57f, -10.69f)
                arcTo(96f, 96f, 0f, false, false, 42.91f, 94f)
                arcToRelative(8f, 8f, 0f, true, false, 10.18f, 12.33f)
                arcToRelative(80.09f, 80.09f, 0f, false, true, 88f, -9.17f)
                lineTo(121.06f, 132f)
                arcTo(8f, 8f, 0f, false, false, 128f, 144f)
                horizontalLineToRelative(62.24f)
                lineToRelative(-14.08f, 70.43f)
                arcToRelative(8f, 8f, 0f, false, false, 6.27f, 9.41f)
                arcTo(7.77f, 7.77f, 0f, false, false, 184f, 224f)
                arcToRelative(8f, 8f, 0f, false, false, 7.83f, -6.43f)
                lineToRelative(16f, -80f)
                arcTo(8f, 8f, 0f, false, false, 200f, 128f)
                close()
            }
        }.build()
        return _WheelchairMotion!!
    }

@Suppress("ObjectPropertyName")
private var _WheelchairMotion: ImageVector? = null
