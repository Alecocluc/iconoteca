package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.EnvelopeOpen: ImageVector
    get() {
        if (_EnvelopeOpen != null) {
            return _EnvelopeOpen!!
        }
        _EnvelopeOpen = ImageVector.Builder(
            name = "EnvelopeOpen",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230.66f, 86f)
                lineToRelative(-96f, -64f)
                arcToRelative(12f, 12f, 0f, false, false, -13.32f, 0f)
                lineToRelative(-96f, 64f)
                arcTo(12f, 12f, 0f, false, false, 20f, 96f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(96f)
                arcTo(12f, 12f, 0f, false, false, 230.66f, 86f)
                close()
                moveTo(89.81f, 152f)
                lineTo(44f, 184.31f)
                verticalLineToRelative(-65f)
                close()
                moveTo(114.36f, 164f)
                horizontalLineToRelative(27.28f)
                lineTo(187f, 196f)
                horizontalLineTo(69.05f)
                close()
                moveTo(166.19f, 152f)
                lineTo(212f, 119.29f)
                verticalLineToRelative(65f)
                close()
                moveTo(128f, 46.42f)
                lineToRelative(74.86f, 49.91f)
                lineTo(141.61f, 140f)
                horizontalLineTo(114.39f)
                lineTo(53.14f, 96.33f)
                close()
            }
        }.build()
        return _EnvelopeOpen!!
    }

@Suppress("ObjectPropertyName")
private var _EnvelopeOpen: ImageVector? = null
