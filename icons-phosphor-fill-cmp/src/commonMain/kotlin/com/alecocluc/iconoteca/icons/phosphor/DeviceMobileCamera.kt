package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.DeviceMobileCamera: ImageVector
    get() {
        if (_DeviceMobileCamera != null) {
            return _DeviceMobileCamera!!
        }
        _DeviceMobileCamera = ImageVector.Builder(
            name = "DeviceMobileCamera",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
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
                moveTo(128f, 72f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 128f, 72f)
                close()
            }
        }.build()
        return _DeviceMobileCamera!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceMobileCamera: ImageVector? = null
