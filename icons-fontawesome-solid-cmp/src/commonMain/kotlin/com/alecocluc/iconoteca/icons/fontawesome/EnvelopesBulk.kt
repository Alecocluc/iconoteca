package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.EnvelopesBulk: ImageVector
    get() {
        if (_EnvelopesBulk != null) {
            return _EnvelopesBulk!!
        }
        _EnvelopesBulk = ImageVector.Builder(
            name = "EnvelopesBulk",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(112f, 0f)
                curveTo(85.5f, 0f, 64f, 21.5f, 64f, 48f)
                lineToRelative(0f, 160f)
                lineToRelative(80f, 0f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                lineToRelative(208f, 0f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineTo(112f, 0f)
                close()
                moveTo(240f, 128f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 32f)
                lineToRelative(80f, 0f)
                curveToRelative(53f, 0f, 96f, 43f, 96f, 96f)
                lineToRelative(0f, 112f)
                lineToRelative(160f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -192f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineToRelative(-288f, 0f)
                close()
                moveToRelative(200f, 64f)
                lineToRelative(48f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                lineToRelative(-48f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                close()
                moveTo(48f, 256f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 10.4f)
                lineToRelative(156.6f, 86.2f)
                curveToRelative(1.1f, 0.6f, 2.2f, 0.9f, 3.4f, 0.9f)
                reflectiveCurveToRelative(2.4f, -0.3f, 3.4f, -0.9f)
                lineTo(320f, 314.4f)
                lineTo(320f, 304f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineTo(48f, 256f)
                close()
                moveTo(320f, 369.2f)
                lineTo(186.6f, 442.6f)
                curveToRelative(-8.1f, 4.5f, -17.3f, 6.8f, -26.6f, 6.8f)
                reflectiveCurveToRelative(-18.4f, -2.4f, -26.6f, -6.8f)
                lineTo(0f, 369.2f)
                lineTo(0f, 464f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(224f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -94.8f)
                close()
            }
        }.build()
        return _EnvelopesBulk!!
    }

@Suppress("ObjectPropertyName")
private var _EnvelopesBulk: ImageVector? = null
