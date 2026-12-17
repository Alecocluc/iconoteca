package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.DeviceTabletSpeaker: ImageVector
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
                moveTo(192f, 26f)
                horizontalLineTo(64f)
                arcTo(22f, 22f, 0f, false, false, 42f, 48f)
                verticalLineTo(208f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, 22f)
                horizontalLineTo(192f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, -22f)
                verticalLineTo(48f)
                arcTo(22f, 22f, 0f, false, false, 192f, 26f)
                close()
                moveToRelative(10f, 182f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, 10f)
                horizontalLineTo(64f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, -10f)
                verticalLineTo(48f)
                arcTo(10f, 10f, 0f, false, true, 64f, 38f)
                horizontalLineTo(192f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                close()
                moveTo(166f, 64f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(64f)
                arcTo(6f, 6f, 0f, false, true, 166f, 64f)
                close()
            }
        }.build()
        return _DeviceTabletSpeaker!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceTabletSpeaker: ImageVector? = null
