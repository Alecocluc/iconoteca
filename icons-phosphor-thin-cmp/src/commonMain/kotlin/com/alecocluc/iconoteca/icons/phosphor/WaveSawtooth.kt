package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.WaveSawtooth: ImageVector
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
                moveTo(234.1f, 131.41f)
                lineToRelative(-104f, 64f)
                arcToRelative(4f, 4f, 0f, false, true, -2.1f, 0.59f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(71.16f)
                lineTo(26.1f, 131.41f)
                arcToRelative(4f, 4f, 0f, false, true, -4.2f, -6.82f)
                lineToRelative(104f, -64f)
                arcTo(4f, 4f, 0f, false, true, 132f, 64f)
                verticalLineTo(184.84f)
                lineToRelative(97.9f, -60.25f)
                arcToRelative(4f, 4f, 0f, true, true, 4.2f, 6.82f)
                close()
            }
        }.build()
        return _WaveSawtooth!!
    }

@Suppress("ObjectPropertyName")
private var _WaveSawtooth: ImageVector? = null
