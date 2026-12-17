package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.EnvelopeSimpleOpen: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 96f)
                lineToRelative(-78.55f, 56f)
                horizontalLineToRelative(-34.9f)
                lineTo(32f, 96f)
                lineToRelative(96f, -64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228.44f, 89.34f)
                lineToRelative(-96f, -64f)
                arcToRelative(8f, 8f, 0f, false, false, -8.88f, 0f)
                lineToRelative(-96f, 64f)
                arcTo(8f, 8f, 0f, false, false, 24f, 96f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(96f)
                arcTo(8f, 8f, 0f, false, false, 228.44f, 89.34f)
                close()
                moveTo(128f, 41.61f)
                lineToRelative(81.91f, 54.61f)
                lineToRelative(-67f, 47.78f)
                horizontalLineTo(113.11f)
                lineToRelative(-67f, -47.78f)
                close()
                moveTo(40f, 200f)
                verticalLineTo(111.53f)
                lineToRelative(65.9f, 47f)
                arcToRelative(8f, 8f, 0f, false, false, 4.65f, 1.49f)
                horizontalLineToRelative(34.9f)
                arcToRelative(8f, 8f, 0f, false, false, 4.65f, -1.49f)
                lineToRelative(65.9f, -47f)
                verticalLineTo(200f)
                close()
            }
        }.build()
        return _EnvelopeSimpleOpen!!
    }

@Suppress("ObjectPropertyName")
private var _EnvelopeSimpleOpen: ImageVector? = null
