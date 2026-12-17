package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.VolumeOff: ImageVector
    get() {
        if (_VolumeOff != null) {
            return _VolumeOff!!
        }
        _VolumeOff = ImageVector.Builder(
            name = "VolumeOff",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 352f)
                lineToRelative(-48f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                lineToRelative(48f, 0f)
                lineToRelative(134.1f, -119.2f)
                curveToRelative(6.4f, -5.7f, 14.6f, -8.8f, 23.1f, -8.8f)
                curveToRelative(19.2f, 0f, 34.8f, 15.6f, 34.8f, 34.8f)
                lineToRelative(0f, 378.4f)
                curveToRelative(0f, 19.2f, -15.6f, 34.8f, -34.8f, 34.8f)
                curveToRelative(-8.5f, 0f, -16.7f, -3.1f, -23.1f, -8.8f)
                lineTo(96f, 352f)
                close()
            }
        }.build()
        return _VolumeOff!!
    }

@Suppress("ObjectPropertyName")
private var _VolumeOff: ImageVector? = null
