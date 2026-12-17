package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.DeviceTabletSpeaker: ImageVector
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
                moveTo(192f, 20f)
                horizontalLineTo(64f)
                arcTo(28f, 28f, 0f, false, false, 36f, 48f)
                verticalLineTo(208f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineTo(192f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                verticalLineTo(48f)
                arcTo(28f, 28f, 0f, false, false, 192f, 20f)
                close()
                moveToRelative(4f, 188f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(172f, 72f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(64f)
                arcTo(12f, 12f, 0f, false, true, 172f, 72f)
                close()
            }
        }.build()
        return _DeviceTabletSpeaker!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceTabletSpeaker: ImageVector? = null
