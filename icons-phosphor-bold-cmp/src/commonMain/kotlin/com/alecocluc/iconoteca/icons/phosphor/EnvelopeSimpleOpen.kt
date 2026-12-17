package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.EnvelopeSimpleOpen: ImageVector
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
                moveTo(128f, 46.42f)
                lineToRelative(74.86f, 49.91f)
                lineTo(141.61f, 140f)
                horizontalLineTo(114.39f)
                lineTo(53.14f, 96.33f)
                close()
                moveTo(44f, 196f)
                verticalLineTo(119.29f)
                lineToRelative(59.58f, 42.48f)
                arcToRelative(12f, 12f, 0f, false, false, 7f, 2.23f)
                horizontalLineToRelative(34.9f)
                arcToRelative(12f, 12f, 0f, false, false, 7f, -2.23f)
                lineTo(212f, 119.29f)
                verticalLineTo(196f)
                close()
            }
        }.build()
        return _EnvelopeSimpleOpen!!
    }

@Suppress("ObjectPropertyName")
private var _EnvelopeSimpleOpen: ImageVector? = null
