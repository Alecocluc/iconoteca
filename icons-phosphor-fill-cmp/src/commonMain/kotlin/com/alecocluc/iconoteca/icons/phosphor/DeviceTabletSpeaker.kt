package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.DeviceTabletSpeaker: ImageVector
    get() {
        if (_DeviceTabletSpeaker != null) {
            return _DeviceTabletSpeaker!!
        }
        _DeviceTabletSpeaker = ImageVector.Builder(
            name = "DeviceTabletSpeaker",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 24f)
                horizontalLineTo(64f)
                arcTo(24f, 24f, 0f, false, false, 40f, 48f)
                verticalLineTo(208f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                horizontalLineTo(192f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                verticalLineTo(48f)
                arcTo(24f, 24f, 0f, false, false, 192f, 24f)
                close()
                moveTo(160f, 72f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
            }
        }.build()
        return _DeviceTabletSpeaker!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceTabletSpeaker: ImageVector? = null
