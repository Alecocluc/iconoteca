package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.EnvelopeOpenText: ImageVector
    get() {
        if (_EnvelopeOpenText != null) {
            return _EnvelopeOpenText!!
        }
        _EnvelopeOpenText = ImageVector.Builder(
            name = "EnvelopeOpenText",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, 33.9f)
                lineTo(96.4f, 175.8f)
                lineTo(254.5f, 293f)
                curveToRelative(5.3f, 3.9f, 11.2f, 6.9f, 17.5f, 8.7f)
                lineTo(272f, 464f)
                curveToRelative(0f, 5.5f, 0.5f, 10.8f, 1.3f, 16f)
                lineTo(96f, 480f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -239.9f)
                curveToRelative(0f, -20.3f, 9.6f, -39.4f, 25.9f, -51.4f)
                lineTo(254.5f, -21f)
                curveToRelative(9.7f, -7.2f, 21.4f, -11f, 33.5f, -11f)
                reflectiveCurveToRelative(23.8f, 3.9f, 33.5f, 11f)
                lineTo(518.1f, 124.7f)
                curveToRelative(7.2f, 5.3f, 13.1f, 12f, 17.4f, 19.6f)
                curveToRelative(-2.5f, -0.2f, -5f, -0.3f, -7.5f, -0.3f)
                lineTo(436.6f, 144f)
                lineTo(288f, 33.9f)
                close()
                moveTo(320f, 240f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                lineToRelative(160f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 224f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-160f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -224f)
                close()
                moveToRelative(80f, 16f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(96f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-96f, 0f)
                close()
                moveToRelative(0f, 96f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(56f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-56f, 0f)
                close()
            }
        }.build()
        return _EnvelopeOpenText!!
    }

@Suppress("ObjectPropertyName")
private var _EnvelopeOpenText: ImageVector? = null
