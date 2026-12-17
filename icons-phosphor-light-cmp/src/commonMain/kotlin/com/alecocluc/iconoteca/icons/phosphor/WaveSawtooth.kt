package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.WaveSawtooth: ImageVector
    get() {
        if (_WaveSawtooth != null) {
            return _WaveSawtooth!!
        }
        _WaveSawtooth = ImageVector.Builder(
            name = "WaveSawtooth",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.14f, 133.11f)
                lineToRelative(-104f, 64f)
                arcTo(6f, 6f, 0f, false, true, 122f, 192f)
                verticalLineTo(74.74f)
                lineTo(27.15f, 133.11f)
                arcToRelative(6f, 6f, 0f, true, true, -6.29f, -10.22f)
                lineToRelative(104f, -64f)
                arcTo(6f, 6f, 0f, false, true, 134f, 64f)
                verticalLineTo(181.26f)
                lineToRelative(94.85f, -58.37f)
                arcToRelative(6f, 6f, 0f, true, true, 6.29f, 10.22f)
                close()
            }
        }.build()
        return _WaveSawtooth!!
    }

@Suppress("ObjectPropertyName")
private var _WaveSawtooth: ImageVector? = null
