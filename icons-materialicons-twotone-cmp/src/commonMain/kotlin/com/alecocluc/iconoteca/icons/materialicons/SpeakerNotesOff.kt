package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.SpeakerNotesOff: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(6f, 11f)
                verticalLineTo(9f)
                lineTo(4f, 7f)
                verticalLineToRelative(10.17f)
                lineTo(5.17f, 16f)
                horizontalLineTo(13f)
                lineToRelative(-5f, -5f)
                horizontalLineTo(6f)
                close()
                moveToRelative(2f, 3f)
                horizontalLineTo(6f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
                moveTo(20f, 4f)
                horizontalLineTo(6.66f)
                lineTo(10f, 7.34f)
                verticalLineTo(6f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-7.34f)
                lineToRelative(1f, 1f)
                horizontalLineTo(18f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-4.34f)
                lineToRelative(5f, 5f)
                horizontalLineTo(20f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 4f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(-1.34f)
                lineToRelative(1.91f, 1.91f)
                arcTo(2.01f, 2.01f, 0f, false, false, 22f, 16f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(4.66f)
                lineToRelative(2f, 2f)
                horizontalLineTo(20f)
                close()
                moveTo(6f, 12f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(12f, -1f)
                verticalLineTo(9f)
                horizontalLineToRelative(-6.34f)
                lineToRelative(2f, 2f)
                close()
                moveToRelative(0f, -3f)
                verticalLineTo(6f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(1.34f)
                lineToRelative(0.66f, 0.66f)
                close()
                moveTo(1.41f, 1.59f)
                lineTo(0f, 3f)
                lineToRelative(2f, 2.01f)
                verticalLineTo(22f)
                lineToRelative(4f, -4f)
                horizontalLineToRelative(9f)
                lineToRelative(5.73f, 5.73f)
                lineToRelative(1.41f, -1.41f)
                lineTo(1.41f, 1.59f)
                close()
                moveTo(5.17f, 16f)
                lineTo(4f, 17.17f)
                verticalLineTo(7f)
                lineToRelative(2f, 2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                lineToRelative(5f, 5f)
                horizontalLineTo(5.17f)
                close()
            }
        }.build()
        return _SpeakerNotesOff!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerNotesOff: ImageVector? = null
