package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Metronome: ImageVector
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
                moveTo(182.63f, 113.85f)
                lineTo(211f, 82.69f)
                arcTo(4f, 4f, 0f, true, false, 205f, 77.31f)
                lineTo(179.82f, 105f)
                lineToRelative(-19.3f, -60.68f)
                arcTo(12f, 12f, 0f, false, false, 149.08f, 36f)
                horizontalLineTo(106.92f)
                arcToRelative(12f, 12f, 0f, false, false, -11.44f, 8.36f)
                lineToRelative(-50.9f, 160f)
                arcTo(12f, 12f, 0f, false, false, 56f, 220f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 11.43f, -15.64f)
                close()
                moveTo(190.19f, 164f)
                horizontalLineTo(137f)
                lineToRelative(39.37f, -43.31f)
                close()
                moveTo(103.1f, 46.79f)
                arcTo(4f, 4f, 0f, false, true, 106.92f, 44f)
                horizontalLineToRelative(42.16f)
                arcToRelative(4f, 4f, 0f, false, true, 3.82f, 2.79f)
                lineToRelative(20.71f, 65.09f)
                lineTo(126.23f, 164f)
                horizontalLineTo(65.81f)
                close()
                moveTo(203.22f, 210.36f)
                arcTo(4f, 4f, 0f, false, true, 200f, 212f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -3.81f, -5.21f)
                lineTo(63.27f, 172f)
                horizontalLineTo(192.73f)
                lineToRelative(11.07f, 34.79f)
                arcTo(4f, 4f, 0f, false, true, 203.22f, 210.36f)
                close()
            }
        }.build()
        return _Metronome!!
    }

@Suppress("ObjectPropertyName")
private var _Metronome: ImageVector? = null
