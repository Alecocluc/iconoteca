package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.EnvelopeSimple: ImageVector
    get() {
        if (_EnvelopeSimple != null) {
            return _EnvelopeSimple!!
        }
        _EnvelopeSimple = ImageVector.Builder(
            name = "EnvelopeSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 44f)
                horizontalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 20f, 56f)
                verticalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 224f, 44f)
                close()
                moveTo(193.15f, 68f)
                lineTo(128f, 127.72f)
                lineTo(62.85f, 68f)
                close()
                moveTo(44f, 188f)
                verticalLineTo(83.28f)
                lineToRelative(75.89f, 69.57f)
                arcToRelative(12f, 12f, 0f, false, false, 16.22f, 0f)
                lineTo(212f, 83.28f)
                verticalLineTo(188f)
                close()
            }
        }.build()
        return _EnvelopeSimple!!
    }

@Suppress("ObjectPropertyName")
private var _EnvelopeSimple: ImageVector? = null
