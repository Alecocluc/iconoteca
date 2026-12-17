package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Compass: ImageVector
    get() {
        if (_Compass != null) {
            return _Compass!!
        }
        _Compass = ImageVector.Builder(
            name = "Compass",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(90f, 90f, 0f, true, true, 90f, -90f)
                arcTo(90.1f, 90.1f, 0f, false, true, 128f, 218f)
                close()
                moveTo(173.32f, 74.63f)
                lineToRelative(-64f, 32f)
                arcToRelative(6f, 6f, 0f, false, false, -2.69f, 2.69f)
                lineToRelative(-32f, 64f)
                arcTo(6f, 6f, 0f, false, false, 80f, 182f)
                arcToRelative(6.06f, 6.06f, 0f, false, false, 2.68f, -0.63f)
                lineToRelative(64f, -32f)
                arcToRelative(6f, 6f, 0f, false, false, 2.69f, -2.69f)
                lineToRelative(32f, -64f)
                arcToRelative(6f, 6f, 0f, false, false, -8.05f, -8.05f)
                close()
                moveToRelative(-33.79f, 64.9f)
                lineTo(93.42f, 162.58f)
                lineToRelative(23f, -46.11f)
                lineToRelative(46.11f, -23f)
                close()
            }
        }.build()
        return _Compass!!
    }

@Suppress("ObjectPropertyName")
private var _Compass: ImageVector? = null
