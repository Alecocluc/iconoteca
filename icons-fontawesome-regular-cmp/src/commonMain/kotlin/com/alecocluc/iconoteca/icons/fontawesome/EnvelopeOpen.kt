package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.EnvelopeOpen: ImageVector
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
                moveTo(512f, 416f)
                curveToRelative(0f, 35.3f, -28.5f, 64f, -63.9f, 64f)
                lineTo(64f, 480f)
                curveToRelative(-35.4f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 164f)
                curveToRelative(0.1f, -15.5f, 7.8f, -30f, 20.5f, -38.8f)
                lineTo(206f, -2.7f)
                curveToRelative(30.1f, -20.7f, 69.8f, -20.7f, 99.9f, 0f)
                lineTo(491.5f, 125.2f)
                curveToRelative(12.8f, 8.8f, 20.4f, 23.3f, 20.5f, 38.8f)
                lineToRelative(0f, 252f)
                close()
                moveTo(64f, 432f)
                lineToRelative(384.1f, 0f)
                curveToRelative(8.8f, 0f, 15.9f, -7.1f, 15.9f, -16f)
                lineToRelative(0f, -191.7f)
                lineToRelative(-154.8f, 117.4f)
                curveToRelative(-31.4f, 23.9f, -74.9f, 23.9f, -106.4f, 0f)
                lineTo(48f, 224.3f)
                lineTo(48f, 416f)
                curveToRelative(0f, 8.9f, 7.2f, 16f, 16f, 16f)
                close()
                moveTo(463.6f, 164.4f)
                lineTo(278.7f, 36.8f)
                curveToRelative(-13.7f, -9.4f, -31.7f, -9.4f, -45.4f, 0f)
                lineTo(48.4f, 164.4f)
                lineTo(231.8f, 303.5f)
                curveToRelative(14.3f, 10.8f, 34.1f, 10.8f, 48.4f, 0f)
                lineTo(463.6f, 164.4f)
                close()
            }
        }.build()
        return _EnvelopeOpen!!
    }

@Suppress("ObjectPropertyName")
private var _EnvelopeOpen: ImageVector? = null
