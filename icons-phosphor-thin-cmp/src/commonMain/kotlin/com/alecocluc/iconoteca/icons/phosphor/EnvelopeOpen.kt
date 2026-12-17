package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.EnvelopeOpen: ImageVector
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
                moveTo(103.63f, 152f)
                lineTo(36f, 199.76f)
                verticalLineToRelative(-96f)
                close()
                moveToRelative(8.19f, 4f)
                horizontalLineToRelative(32.36f)
                lineToRelative(68f, 48f)
                horizontalLineTo(43.86f)
                close()
                moveToRelative(40.55f, -4f)
                lineTo(220f, 103.76f)
                verticalLineToRelative(96f)
                close()
                moveTo(128f, 36.81f)
                lineTo(217f, 96.11f)
                lineTo(144.17f, 148f)
                horizontalLineTo(111.83f)
                lineTo(39.05f, 96.11f)
                close()
            }
        }.build()
        return _EnvelopeOpen!!
    }

@Suppress("ObjectPropertyName")
private var _EnvelopeOpen: ImageVector? = null
