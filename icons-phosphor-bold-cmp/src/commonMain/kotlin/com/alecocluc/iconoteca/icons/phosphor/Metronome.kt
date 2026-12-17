package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Metronome: ImageVector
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
                moveTo(219.05f, 201.94f)
                lineToRelative(-27.4f, -86.12f)
                lineToRelative(25.23f, -27.75f)
                arcToRelative(12f, 12f, 0f, false, false, -17.76f, -16.14f)
                lineTo(183.24f, 89.39f)
                lineToRelative(-15.1f, -47.45f)
                arcTo(19.93f, 19.93f, 0f, false, false, 149.08f, 28f)
                horizontalLineTo(106.91f)
                arcTo(19.93f, 19.93f, 0f, false, false, 87.85f, 41.94f)
                lineToRelative(-50.91f, 160f)
                arcTo(20f, 20f, 0f, false, false, 56f, 228f)
                horizontalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 19.06f, -26.06f)
                close()
                moveTo(179.25f, 156f)
                horizontalLineTo(155.12f)
                lineTo(173f, 136.34f)
                close()
                moveTo(109.83f, 52f)
                horizontalLineToRelative(36.33f)
                lineToRelative(18.42f, 57.91f)
                lineTo(122.69f, 156f)
                horizontalLineTo(76.74f)
                close()
                moveTo(61.47f, 204f)
                lineToRelative(7.63f, -24f)
                horizontalLineTo(186.89f)
                lineToRelative(7.63f, 24f)
                close()
            }
        }.build()
        return _Metronome!!
    }

@Suppress("ObjectPropertyName")
private var _Metronome: ImageVector? = null
