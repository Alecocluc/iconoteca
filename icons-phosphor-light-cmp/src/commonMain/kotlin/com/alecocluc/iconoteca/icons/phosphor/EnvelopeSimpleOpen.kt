package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.EnvelopeSimpleOpen: ImageVector
    get() {
        if (_EnvelopeSimpleOpen != null) {
            return _EnvelopeSimpleOpen!!
        }
        _EnvelopeSimpleOpen = ImageVector.Builder(
            name = "EnvelopeSimpleOpen",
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
                moveTo(128f, 39.21f)
                lineToRelative(85.43f, 57f)
                lineTo(143.53f, 146f)
                horizontalLineTo(112.47f)
                lineTo(42.57f, 96.17f)
                close()
                moveTo(216f, 202f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(107.65f)
                lineToRelative(69.06f, 49.24f)
                arcToRelative(6.06f, 6.06f, 0f, false, false, 3.49f, 1.11f)
                horizontalLineToRelative(34.9f)
                arcToRelative(6.06f, 6.06f, 0f, false, false, 3.49f, -1.11f)
                lineTo(218f, 107.65f)
                verticalLineTo(200f)
                arcTo(2f, 2f, 0f, false, true, 216f, 202f)
                close()
            }
        }.build()
        return _EnvelopeSimpleOpen!!
    }

@Suppress("ObjectPropertyName")
private var _EnvelopeSimpleOpen: ImageVector? = null
