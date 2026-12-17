package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Pulse: ImageVector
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
                moveTo(236f, 128f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(202.47f)
                lineToRelative(-38.89f, 77.79f)
                arcTo(4f, 4f, 0f, false, true, 160f, 212f)
                horizontalLineToRelative(-0.2f)
                arcToRelative(4f, 4f, 0f, false, true, -3.54f, -2.58f)
                lineToRelative(-60.59f, -159f)
                lineToRelative(-36f, 79.28f)
                arcTo(4f, 4f, 0f, false, true, 56f, 132f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(53.42f)
                lineTo(92.36f, 38.35f)
                arcToRelative(4f, 4f, 0f, false, true, 7.38f, 0.23f)
                lineTo(160.5f, 198.06f)
                lineToRelative(35.92f, -71.85f)
                arcTo(4f, 4f, 0f, false, true, 200f, 124f)
                horizontalLineToRelative(32f)
                arcTo(4f, 4f, 0f, false, true, 236f, 128f)
                close()
            }
        }.build()
        return _Pulse!!
    }

@Suppress("ObjectPropertyName")
private var _Pulse: ImageVector? = null
