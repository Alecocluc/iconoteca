package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.DeviceMobileSpeaker: ImageVector
    get() {
        if (_DeviceMobileSpeaker != null) {
            return _DeviceMobileSpeaker!!
        }
        _DeviceMobileSpeaker = ImageVector.Builder(
            name = "DeviceMobileSpeaker",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 12f)
                horizontalLineTo(80f)
                arcTo(28f, 28f, 0f, false, false, 52f, 40f)
                verticalLineTo(216f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineToRelative(96f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                verticalLineTo(40f)
                arcTo(28f, 28f, 0f, false, false, 176f, 12f)
                close()
                moveToRelative(4f, 204f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(164f, 64f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(48f)
                arcTo(12f, 12f, 0f, false, true, 164f, 64f)
                close()
            }
        }.build()
        return _DeviceMobileSpeaker!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceMobileSpeaker: ImageVector? = null
