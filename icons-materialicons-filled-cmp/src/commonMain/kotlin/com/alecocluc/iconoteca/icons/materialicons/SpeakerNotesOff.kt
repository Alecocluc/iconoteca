package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.SpeakerNotesOff: ImageVector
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
                moveToRelative(10.54f, 11f)
                lineToRelative(-0.54f, -0.54f)
                lineTo(7.54f, 8f)
                lineTo(6f, 6.46f)
                lineTo(2.38f, 2.84f)
                lineTo(1.27f, 1.73f)
                lineTo(0f, 3f)
                lineToRelative(2.01f, 2.01f)
                lineTo(2f, 22f)
                lineToRelative(4f, -4f)
                horizontalLineToRelative(9f)
                lineToRelative(5.73f, 5.73f)
                lineTo(22f, 22.46f)
                lineTo(17.54f, 18f)
                lineToRelative(-7f, -7f)
                close()
                moveTo(8f, 14f)
                horizontalLineTo(6f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(-2f, -3f)
                verticalLineTo(9f)
                lineToRelative(2f, 2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(14f, -9f)
                horizontalLineTo(4.08f)
                lineTo(10f, 7.92f)
                verticalLineTo(6f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-7.92f)
                lineToRelative(1f, 1f)
                horizontalLineTo(18f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-4.92f)
                lineToRelative(6.99f, 6.99f)
                curveTo(21.14f, 17.95f, 22f, 17.08f, 22f, 16f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
            }
        }.build()
        return _SpeakerNotesOff!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerNotesOff: ImageVector? = null
