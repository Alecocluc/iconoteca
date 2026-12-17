package com.alecocluc.iconoteca.icons.radix

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Radix.StretchVertically: ImageVector
    get() {
        if (_StretchVertically != null) {
            return _StretchVertically!!
        }
        _StretchVertically = ImageVector.Builder(
            name = "StretchVertically",
            defaultWidth = 15.dp,
            defaultHeight = 15.dp,
            viewportWidth = 15f,
            viewportHeight = 15f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.4999f, 14f)
                curveTo(13.776f, 14f, 13.9999f, 14.2239f, 13.9999f, 14.5f)
                curveTo(13.9999f, 14.7761f, 13.776f, 15f, 13.4999f, 15f)
                horizontalLineTo(1.49988f)
                curveTo(1.22373f, 15f, 0.999877f, 14.7761f, 0.999877f, 14.5f)
                curveTo(0.999877f, 14.2239f, 1.22373f, 14f, 1.49988f, 14f)
                horizontalLineTo(5.99987f)
                verticalLineTo(1.00001f)
                horizontalLineTo(1.49988f)
                curveTo(1.22373f, 1.00001f, 0.999877f, 0.776157f, 0.999877f, 0.500015f)
                curveTo(0.999877f, 0.223873f, 1.22373f, 1.52688e-05f, 1.49988f, 1.52588e-05f)
                horizontalLineTo(13.4999f)
                curveTo(13.776f, 1.5452e-05f, 13.9999f, 0.223873f, 13.9999f, 0.500015f)
                curveTo(13.9999f, 0.776157f, 13.776f, 1.00001f, 13.4999f, 1.00001f)
                horizontalLineTo(8.99987f)
                verticalLineTo(14f)
                horizontalLineTo(13.4999f)
                close()
            }
        }.build()
        return _StretchVertically!!
    }

@Suppress("ObjectPropertyName")
private var _StretchVertically: ImageVector? = null
