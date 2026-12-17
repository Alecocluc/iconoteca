package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MicrophoneLines: ImageVector
    get() {
        if (_MicrophoneLines != null) {
            return _MicrophoneLines!!
        }
        _MicrophoneLines = ImageVector.Builder(
            name = "MicrophoneLines",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 96f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                curveToRelative(50.3f, 0f, 91.6f, 38.7f, 95.7f, 88f)
                lineTo(232f, 88f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(56f, 0f)
                lineToRelative(0f, 48f)
                lineToRelative(-56f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(55.7f, 0f)
                curveToRelative(-4.1f, 49.3f, -45.3f, 88f, -95.7f, 88f)
                curveToRelative(-53f, 0f, -96f, -43f, -96f, -96f)
                lineTo(96f, 96f)
                close()
                moveTo(24f, 160f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 40f)
                curveToRelative(0f, 79.5f, 64.5f, 144f, 144f, 144f)
                reflectiveCurveToRelative(144f, -64.5f, 144f, -144f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 40f)
                curveToRelative(0f, 97.9f, -73.3f, 178.7f, -168f, 190.5f)
                lineToRelative(0f, 49.5f)
                lineToRelative(48f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-144f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                lineToRelative(48f, 0f)
                lineToRelative(0f, -49.5f)
                curveTo(73.3f, 402.7f, 0f, 321.9f, 0f, 224f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                close()
            }
        }.build()
        return _MicrophoneLines!!
    }

@Suppress("ObjectPropertyName")
private var _MicrophoneLines: ImageVector? = null
