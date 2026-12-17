package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.PhotoCameraBack: ImageVector
    get() {
        if (_PhotoCameraBack != null) {
            return _PhotoCameraBack!!
        }
        _PhotoCameraBack = ImageVector.Builder(
            name = "PhotoCameraBack",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.83f, 5f)
                lineTo(15f, 3f)
                horizontalLineTo(9f)
                lineTo(7.17f, 5f)
                horizontalLineTo(2f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(20f)
                verticalLineTo(5f)
                horizontalLineToRelative(-5.17f)
                close()
                moveTo(6f, 17f)
                lineToRelative(3f, -4f)
                lineToRelative(2.25f, 3f)
                lineToRelative(3f, -4f)
                lineTo(18f, 17f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _PhotoCameraBack!!
    }

@Suppress("ObjectPropertyName")
private var _PhotoCameraBack: ImageVector? = null
