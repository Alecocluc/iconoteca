package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.DeviceMobileSpeaker: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 40f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(80f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, true, 80f, 24f)
                horizontalLineToRelative(96f)
                arcTo(16f, 16f, 0f, false, true, 192f, 40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 16f)
                horizontalLineTo(80f)
                arcTo(24f, 24f, 0f, false, false, 56f, 40f)
                verticalLineTo(216f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                horizontalLineToRelative(96f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                verticalLineTo(40f)
                arcTo(24f, 24f, 0f, false, false, 176f, 16f)
                close()
                moveToRelative(8f, 200f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                close()
                moveTo(168f, 56f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(64f)
                arcTo(8f, 8f, 0f, false, true, 168f, 56f)
                close()
            }
        }.build()
        return _DeviceMobileSpeaker!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceMobileSpeaker: ImageVector? = null
