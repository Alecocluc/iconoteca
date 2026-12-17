package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.EnvelopeCircleCheck: ImageVector
    get() {
        if (_EnvelopeCircleCheck != null) {
            return _EnvelopeCircleCheck!!
        }
        _EnvelopeCircleCheck = ImageVector.Builder(
            name = "EnvelopeCircleCheck",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 112f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                lineToRelative(416f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 81.4f)
                curveToRelative(-24.4f, -11.2f, -51.4f, -17.4f, -80f, -17.4f)
                curveToRelative(-87.7f, 0f, -161.7f, 58.8f, -184.7f, 139.2f)
                curveToRelative(-7.1f, -1.3f, -14.1f, -4.2f, -20.1f, -8.8f)
                lineToRelative(-208f, -156f)
                curveTo(71.1f, 141.3f, 64f, 127.1f, 64f, 112f)
                close()
                moveTo(304f, 368f)
                curveToRelative(0f, 28.6f, 6.2f, 55.6f, 17.4f, 80f)
                lineTo(128f, 448f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -188f)
                lineToRelative(198.4f, 148.8f)
                curveToRelative(12.6f, 9.4f, 26.9f, 15.4f, 41.7f, 17.9f)
                curveToRelative(0f, 1.8f, -0.1f, 3.5f, -0.1f, 5.3f)
                close()
                moveToRelative(48f, 0f)
                arcToRelative(144f, 144f, 0f, true, true, 288f, 0f)
                arcToRelative(144f, 144f, 0f, true, true, -288f, 0f)
                close()
                moveToRelative(201.4f, -60.9f)
                curveToRelative(-7.1f, -5.2f, -17.2f, -3.6f, -22.4f, 3.5f)
                lineToRelative(-53f, 72.9f)
                lineToRelative(-26.8f, -26.8f)
                curveToRelative(-6.2f, -6.2f, -16.4f, -6.2f, -22.6f, 0f)
                reflectiveCurveToRelative(-6.2f, 16.4f, 0f, 22.6f)
                lineToRelative(40f, 40f)
                curveToRelative(3.3f, 3.3f, 7.9f, 5f, 12.6f, 4.6f)
                reflectiveCurveToRelative(8.9f, -2.8f, 11.7f, -6.5f)
                lineToRelative(64f, -88f)
                curveToRelative(5.2f, -7.1f, 3.6f, -17.2f, -3.5f, -22.3f)
                close()
            }
        }.build()
        return _EnvelopeCircleCheck!!
    }

@Suppress("ObjectPropertyName")
private var _EnvelopeCircleCheck: ImageVector? = null
