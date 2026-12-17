package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.EnvelopeSimple: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 56f)
                lineToRelative(-96f, 88f)
                lineTo(32f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 48f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(8f, 8f, 0f, false, false, 224f, 48f)
                close()
                moveTo(203.43f, 64f)
                lineTo(128f, 133.15f)
                lineTo(52.57f, 64f)
                close()
                moveTo(216f, 192f)
                horizontalLineTo(40f)
                verticalLineTo(74.19f)
                lineToRelative(82.59f, 75.71f)
                arcToRelative(8f, 8f, 0f, false, false, 10.82f, 0f)
                lineTo(216f, 74.19f)
                verticalLineTo(192f)
                close()
            }
        }.build()
        return _EnvelopeSimple!!
    }

@Suppress("ObjectPropertyName")
private var _EnvelopeSimple: ImageVector? = null
