package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.WaveSawtooth: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 64f)
                verticalLineToRelative(64f)
                horizontalLineTo(24f)
                close()
                moveToRelative(104f, 64f)
                horizontalLineTo(128f)
                verticalLineToRelative(64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236.19f, 134.81f)
                lineToRelative(-104f, 64f)
                arcTo(8f, 8f, 0f, false, true, 120f, 192f)
                verticalLineTo(78.32f)
                lineTo(28.19f, 134.81f)
                arcToRelative(8f, 8f, 0f, false, true, -8.38f, -13.62f)
                lineToRelative(104f, -64f)
                arcTo(8f, 8f, 0f, false, true, 136f, 64f)
                verticalLineTo(177.68f)
                lineToRelative(91.81f, -56.49f)
                arcToRelative(8f, 8f, 0f, false, true, 8.38f, 13.62f)
                close()
            }
        }.build()
        return _WaveSawtooth!!
    }

@Suppress("ObjectPropertyName")
private var _WaveSawtooth: ImageVector? = null
