package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.EnvelopeSimpleOpen: ImageVector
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
                moveTo(226.22f, 92.67f)
                lineToRelative(-96f, -64f)
                arcToRelative(4f, 4f, 0f, false, false, -4.44f, 0f)
                lineToRelative(-96f, 64f)
                arcTo(4f, 4f, 0f, false, false, 28f, 96f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(96f)
                arcTo(4f, 4f, 0f, false, false, 226.22f, 92.67f)
                close()
                moveTo(128f, 36.81f)
                lineTo(217f, 96.11f)
                lineTo(144.17f, 148f)
                horizontalLineTo(111.83f)
                lineTo(39.05f, 96.11f)
                close()
                moveTo(216f, 204f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(103.76f)
                lineToRelative(72.22f, 51.5f)
                arcToRelative(4f, 4f, 0f, false, false, 2.33f, 0.74f)
                horizontalLineToRelative(34.9f)
                arcToRelative(4f, 4f, 0f, false, false, 2.33f, -0.74f)
                lineTo(220f, 103.76f)
                verticalLineTo(200f)
                arcTo(4f, 4f, 0f, false, true, 216f, 204f)
                close()
            }
        }.build()
        return _EnvelopeSimpleOpen!!
    }

@Suppress("ObjectPropertyName")
private var _EnvelopeSimpleOpen: ImageVector? = null
