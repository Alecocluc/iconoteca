package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.CameraIndoor: ImageVector
    get() {
        if (_CameraIndoor != null) {
            return _CameraIndoor!!
        }
        _CameraIndoor = ImageVector.Builder(
            name = "CameraIndoor",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3f)
                lineTo(4f, 9f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(16f)
                verticalLineTo(9f)
                lineToRelative(-8f, -6f)
                close()
                moveToRelative(4f, 13.06f)
                lineTo(14f, 15f)
                verticalLineToRelative(2f)
                horizontalLineTo(8f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                lineToRelative(2f, -1.06f)
                verticalLineToRelative(4.12f)
                close()
            }
        }.build()
        return _CameraIndoor!!
    }

@Suppress("ObjectPropertyName")
private var _CameraIndoor: ImageVector? = null
