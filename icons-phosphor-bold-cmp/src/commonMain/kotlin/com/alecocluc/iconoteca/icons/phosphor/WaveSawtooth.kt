package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.WaveSawtooth: ImageVector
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
                moveTo(238.29f, 138.22f)
                lineToRelative(-104f, 64f)
                arcTo(12f, 12f, 0f, false, true, 116f, 192f)
                verticalLineTo(85.47f)
                lineTo(30.29f, 138.22f)
                arcToRelative(12f, 12f, 0f, false, true, -12.58f, -20.44f)
                lineToRelative(104f, -64f)
                arcTo(12f, 12f, 0f, false, true, 140f, 64f)
                verticalLineTo(170.53f)
                lineToRelative(85.71f, -52.75f)
                arcToRelative(12f, 12f, 0f, true, true, 12.58f, 20.44f)
                close()
            }
        }.build()
        return _WaveSawtooth!!
    }

@Suppress("ObjectPropertyName")
private var _WaveSawtooth: ImageVector? = null
