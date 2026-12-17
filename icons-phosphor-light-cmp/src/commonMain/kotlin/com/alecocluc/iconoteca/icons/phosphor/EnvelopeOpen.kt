package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.EnvelopeOpen: ImageVector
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
                moveTo(227.33f, 91f)
                lineToRelative(-96f, -64f)
                arcToRelative(6f, 6f, 0f, false, false, -6.66f, 0f)
                lineToRelative(-96f, 64f)
                arcTo(6f, 6f, 0f, false, false, 26f, 96f)
                verticalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(96f)
                arcTo(6f, 6f, 0f, false, false, 227.33f, 91f)
                close()
                moveTo(100.18f, 152f)
                lineTo(38f, 195.9f)
                verticalLineTo(107.65f)
                close()
                moveToRelative(12.27f, 6f)
                horizontalLineToRelative(31.1f)
                lineToRelative(62.29f, 44f)
                horizontalLineTo(50.16f)
                close()
                moveToRelative(43.37f, -6f)
                lineTo(218f, 107.65f)
                verticalLineTo(195.9f)
                close()
                moveTo(128f, 39.21f)
                lineToRelative(85.43f, 57f)
                lineTo(143.53f, 146f)
                horizontalLineTo(112.47f)
                lineTo(42.57f, 96.17f)
                close()
            }
        }.build()
        return _EnvelopeOpen!!
    }

@Suppress("ObjectPropertyName")
private var _EnvelopeOpen: ImageVector? = null
