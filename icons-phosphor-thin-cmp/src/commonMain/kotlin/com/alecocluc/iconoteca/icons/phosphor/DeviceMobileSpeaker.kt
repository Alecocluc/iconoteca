package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.DeviceMobileSpeaker: ImageVector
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
                moveTo(176f, 20f)
                horizontalLineTo(80f)
                arcTo(20f, 20f, 0f, false, false, 60f, 40f)
                verticalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(96f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 176f, 20f)
                close()
                moveToRelative(12f, 196f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, true, 80f, 28f)
                horizontalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                close()
                moveTo(164f, 56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(64f)
                arcTo(4f, 4f, 0f, false, true, 164f, 56f)
                close()
            }
        }.build()
        return _DeviceMobileSpeaker!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceMobileSpeaker: ImageVector? = null
