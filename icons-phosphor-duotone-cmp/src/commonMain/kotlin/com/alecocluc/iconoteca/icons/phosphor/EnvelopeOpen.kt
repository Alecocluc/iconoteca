package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.EnvelopeOpen: ImageVector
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
                moveTo(96.72f, 152f)
                lineTo(40f, 192f)
                verticalLineTo(111.53f)
                close()
                moveToRelative(16.37f, 8f)
                horizontalLineToRelative(29.82f)
                lineToRelative(56.63f, 40f)
                horizontalLineTo(56.46f)
                close()
                moveToRelative(46.19f, -8f)
                lineTo(216f, 111.53f)
                verticalLineTo(192f)
                close()
                moveTo(128f, 41.61f)
                lineToRelative(81.91f, 54.61f)
                lineToRelative(-67f, 47.78f)
                horizontalLineTo(113.11f)
                lineToRelative(-67f, -47.78f)
                close()
            }
        }.build()
        return _EnvelopeOpen!!
    }

@Suppress("ObjectPropertyName")
private var _EnvelopeOpen: ImageVector? = null
