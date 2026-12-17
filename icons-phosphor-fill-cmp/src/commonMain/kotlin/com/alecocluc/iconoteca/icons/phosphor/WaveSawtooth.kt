package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.WaveSawtooth: ImageVector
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
                moveTo(216f, 40f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 216f, 40f)
                close()
                moveToRelative(-11.56f, 94.66f)
                lineToRelative(-72f, 48f)
                arcTo(8f, 8f, 0f, false, true, 128f, 184f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(95f)
                lineTo(60.44f, 134.66f)
                arcToRelative(8f, 8f, 0f, true, true, -8.88f, -13.32f)
                lineToRelative(72f, -48f)
                arcTo(8f, 8f, 0f, false, true, 136f, 80f)
                verticalLineToRelative(81.05f)
                lineToRelative(59.56f, -39.71f)
                arcToRelative(8f, 8f, 0f, false, true, 8.88f, 13.32f)
                close()
            }
        }.build()
        return _WaveSawtooth!!
    }

@Suppress("ObjectPropertyName")
private var _WaveSawtooth: ImageVector? = null
