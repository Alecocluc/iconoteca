package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.WheelchairMotion: ImageVector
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
                moveTo(176f, 76f)
                arcToRelative(28f, 28f, 0f, true, false, -28f, -28f)
                arcTo(28f, 28f, 0f, false, false, 176f, 76f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 176f, 28f)
                close()
                moveTo(164f, 168f)
                arcToRelative(60f, 60f, 0f, true, true, -60f, -60f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                arcToRelative(52f, 52f, 0f, true, false, 52f, 52f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(39.09f, -34.54f)
                arcToRelative(4f, 4f, 0f, false, true, 0.83f, 3.32f)
                lineToRelative(-16f, 80f)
                arcTo(4f, 4f, 0f, false, true, 184f, 220f)
                arcToRelative(3.44f, 3.44f, 0f, false, true, -0.78f, -0.08f)
                arcToRelative(4f, 4f, 0f, false, true, -3.14f, -4.7f)
                lineToRelative(15f, -75.22f)
                horizontalLineTo(128f)
                arcToRelative(4f, 4f, 0f, false, true, -3.47f, -6f)
                lineToRelative(22.08f, -38.42f)
                arcToRelative(84.05f, 84.05f, 0f, false, false, -96.06f, 7.61f)
                arcTo(4f, 4f, 0f, false, true, 45.45f, 97f)
                arcToRelative(92f, 92f, 0f, false, true, 108.73f, -6.15f)
                arcToRelative(4f, 4f, 0f, false, true, 1.29f, 5.34f)
                lineTo(134.91f, 132f)
                horizontalLineTo(200f)
                arcTo(4f, 4f, 0f, false, true, 203.09f, 133.46f)
                close()
            }
        }.build()
        return _WheelchairMotion!!
    }

@Suppress("ObjectPropertyName")
private var _WheelchairMotion: ImageVector? = null
