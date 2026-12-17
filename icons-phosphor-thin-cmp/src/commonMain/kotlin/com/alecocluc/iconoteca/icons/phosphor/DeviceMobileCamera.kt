package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.DeviceMobileCamera: ImageVector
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
                moveTo(136f, 60f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 136f, 60f)
                close()
            }
        }.build()
        return _DeviceMobileCamera!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceMobileCamera: ImageVector? = null
