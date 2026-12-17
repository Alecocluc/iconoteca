package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SpeakerNotesOff: ImageVector
    get() {
        if (_SpeakerNotesOff != null) {
            return _SpeakerNotesOff!!
        }
        _SpeakerNotesOff = ImageVector.Builder(
            name = "SpeakerNotesOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.91f, 2.36f)
                curveToRelative(-0.35f, -0.35f, -0.92f, -0.35f, -1.27f, 0f)
                reflectiveCurveToRelative(-0.35f, 0.92f, 0f, 1.27f)
                lineToRelative(1.38f, 1.38f)
                lineTo(2f, 22f)
                lineToRelative(4f, -4f)
                horizontalLineToRelative(9f)
                lineToRelative(5.09f, 5.09f)
                curveToRelative(0.35f, 0.35f, 0.92f, 0.35f, 1.27f, 0f)
                reflectiveCurveToRelative(0.35f, -0.92f, 0f, -1.27f)
                lineTo(1.91f, 2.36f)
                close()
                moveTo(7f, 14f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
                moveToRelative(0f, -3f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
                moveToRelative(13f, -9f)
                horizontalLineTo(4.08f)
                lineToRelative(7f, 7f)
                horizontalLineTo(17f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                horizontalLineToRelative(-3.92f)
                lineToRelative(6.99f, 6.99f)
                curveTo(21.14f, 17.95f, 22f, 17.08f, 22f, 16f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-3f, 6f)
                horizontalLineToRelative(-6f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(6f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
            }
        }.build()
        return _SpeakerNotesOff!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerNotesOff: ImageVector? = null
