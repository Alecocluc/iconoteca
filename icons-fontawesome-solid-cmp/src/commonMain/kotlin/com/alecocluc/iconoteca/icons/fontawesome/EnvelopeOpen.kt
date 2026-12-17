package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.EnvelopeOpen: ImageVector
    get() {
        if (_EnvelopeOpen != null) {
            return _EnvelopeOpen!!
        }
        _EnvelopeOpen = ImageVector.Builder(
            name = "EnvelopeOpen",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64.4f, 175.8f)
                lineTo(256f, 33.9f)
                lineTo(447.6f, 175.8f)
                lineTo(289.5f, 293f)
                curveToRelative(-9.7f, 7.2f, -21.4f, 11f, -33.5f, 11f)
                reflectiveCurveToRelative(-23.8f, -3.9f, -33.5f, -11f)
                lineTo(64.4f, 175.8f)
                close()
                moveTo(256f, -32f)
                curveToRelative(-12.1f, 0f, -23.8f, 3.9f, -33.5f, 11f)
                lineTo(25.9f, 124.7f)
                curveTo(9.6f, 136.8f, 0f, 155.8f, 0f, 176.1f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(384f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -239.9f)
                curveToRelative(0f, -20.3f, -9.6f, -39.4f, -25.9f, -51.4f)
                lineTo(289.5f, -21f)
                curveToRelative(-9.7f, -7.2f, -21.4f, -11f, -33.5f, -11f)
                close()
            }
        }.build()
        return _EnvelopeOpen!!
    }

@Suppress("ObjectPropertyName")
private var _EnvelopeOpen: ImageVector? = null
