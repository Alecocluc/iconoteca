package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.EnvelopeSimple: ImageVector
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
                moveTo(224f, 52f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(56f)
                arcTo(4f, 4f, 0f, false, false, 224f, 52f)
                close()
                moveToRelative(-10.28f, 8f)
                lineTo(128f, 138.57f)
                lineTo(42.28f, 60f)
                close()
                moveTo(216f, 196f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(65.09f)
                lineTo(125.3f, 147f)
                arcToRelative(4f, 4f, 0f, false, false, 5.4f, 0f)
                lineTo(220f, 65.09f)
                verticalLineTo(192f)
                arcTo(4f, 4f, 0f, false, true, 216f, 196f)
                close()
            }
        }.build()
        return _EnvelopeSimple!!
    }

@Suppress("ObjectPropertyName")
private var _EnvelopeSimple: ImageVector? = null
