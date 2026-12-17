package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Metronome: ImageVector
    get() {
        if (_Metronome != null) {
            return _Metronome!!
        }
        _Metronome = ImageVector.Builder(
            name = "Metronome",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.33f, 203.75f)
                lineToRelative(-28.45f, -89.41f)
                lineTo(212.43f, 84f)
                arcTo(6f, 6f, 0f, false, false, 203.55f, 76f)
                lineToRelative(-22.87f, 25.17f)
                lineTo(162.42f, 43.75f)
                arcTo(13.94f, 13.94f, 0f, false, false, 149.08f, 34f)
                horizontalLineTo(106.92f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, -13.34f, 9.75f)
                lineToRelative(-50.91f, 160f)
                arcTo(14f, 14f, 0f, false, false, 56f, 222f)
                horizontalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 13.34f, -18.25f)
                close()
                moveTo(187.45f, 162f)
                horizontalLineTo(141.56f)
                lineToRelative(34f, -37.39f)
                close()
                moveTo(105f, 47.39f)
                arcTo(2f, 2f, 0f, false, true, 106.92f, 46f)
                horizontalLineToRelative(42.16f)
                arcTo(2f, 2f, 0f, false, true, 151f, 47.39f)
                lineToRelative(20.36f, 64f)
                lineToRelative(-46f, 50.61f)
                horizontalLineTo(68.55f)
                close()
                moveTo(201.6f, 209.18f)
                arcTo(1.94f, 1.94f, 0f, false, true, 200f, 210f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, -1.9f, -2.61f)
                lineTo(64.73f, 174f)
                horizontalLineTo(191.27f)
                lineToRelative(10.62f, 33.39f)
                arcTo(1.94f, 1.94f, 0f, false, true, 201.6f, 209.18f)
                close()
            }
        }.build()
        return _Metronome!!
    }

@Suppress("ObjectPropertyName")
private var _Metronome: ImageVector? = null
