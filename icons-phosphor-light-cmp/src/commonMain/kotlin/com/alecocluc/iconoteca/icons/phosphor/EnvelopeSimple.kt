package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.EnvelopeSimple: ImageVector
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
                moveTo(224f, 50f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(192f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(56f)
                arcTo(6f, 6f, 0f, false, false, 224f, 50f)
                close()
                moveTo(208.58f, 62f)
                lineTo(128f, 135.86f)
                lineTo(47.42f, 62f)
                close()
                moveTo(216f, 194f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(69.64f)
                lineToRelative(86f, 78.78f)
                arcToRelative(6f, 6f, 0f, false, false, 8.1f, 0f)
                lineTo(218f, 69.64f)
                verticalLineTo(192f)
                arcTo(2f, 2f, 0f, false, true, 216f, 194f)
                close()
            }
        }.build()
        return _EnvelopeSimple!!
    }

@Suppress("ObjectPropertyName")
private var _EnvelopeSimple: ImageVector? = null
