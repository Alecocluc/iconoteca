package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Pulse: ImageVector
    get() {
        if (_Pulse != null) {
            return _Pulse!!
        }
        _Pulse = ImageVector.Builder(
            name = "Pulse",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(244f, 128f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(207.42f)
                lineToRelative(-36.69f, 73.37f)
                arcTo(12f, 12f, 0f, false, true, 160f, 220f)
                horizontalLineToRelative(-0.6f)
                arcToRelative(12f, 12f, 0f, false, true, -10.61f, -7.72f)
                lineTo(95f, 71.15f)
                lineTo(66.92f, 133f)
                arcTo(12f, 12f, 0f, false, true, 56f, 140f)
                horizontalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(48.27f)
                lineTo(85.08f, 35f)
                arcToRelative(12f, 12f, 0f, false, true, 22.13f, 0.7f)
                lineToRelative(54.28f, 142.46f)
                lineToRelative(27.78f, -55.56f)
                arcTo(12f, 12f, 0f, false, true, 200f, 116f)
                horizontalLineToRelative(32f)
                arcTo(12f, 12f, 0f, false, true, 244f, 128f)
                close()
            }
        }.build()
        return _Pulse!!
    }

@Suppress("ObjectPropertyName")
private var _Pulse: ImageVector? = null
