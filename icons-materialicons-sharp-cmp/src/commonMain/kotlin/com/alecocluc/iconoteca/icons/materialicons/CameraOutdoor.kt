package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.CameraOutdoor: ImageVector
    get() {
        if (_CameraOutdoor != null) {
            return _CameraOutdoor!!
        }
        _CameraOutdoor = ImageVector.Builder(
            name = "CameraOutdoor",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 14f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-2f)
                lineToRelative(2f, 1.06f)
                verticalLineToRelative(-4.12f)
                lineTo(18f, 14f)
                close()
                moveTo(12f, 3f)
                lineTo(4f, 9f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-2f)
                horizontalLineTo(6f)
                verticalLineToRelative(-9f)
                lineToRelative(6f, -4.5f)
                lineToRelative(6f, 4.5f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineTo(9f)
                lineToRelative(-8f, -6f)
                close()
            }
        }.build()
        return _CameraOutdoor!!
    }

@Suppress("ObjectPropertyName")
private var _CameraOutdoor: ImageVector? = null
