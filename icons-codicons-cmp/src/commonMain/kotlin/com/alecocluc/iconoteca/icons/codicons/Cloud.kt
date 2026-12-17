package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.Cloud: ImageVector
    get() {
        if (_Cloud != null) {
            return _Cloud!!
        }
        _Cloud = ImageVector.Builder(
            name = "Cloud",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 4f)
                curveTo(6.34315f, 4f, 5f, 5.34315f, 5f, 7f)
                curveTo(5f, 7.27614f, 4.77614f, 7.5f, 4.5f, 7.5f)
                horizontalLineTo(4.25f)
                curveTo(3.00736f, 7.5f, 2f, 8.50736f, 2f, 9.75f)
                curveTo(2f, 10.9926f, 3.00736f, 12f, 4.25f, 12f)
                horizontalLineTo(11.75f)
                curveTo(12.9926f, 12f, 14f, 10.9926f, 14f, 9.75f)
                curveTo(14f, 8.50736f, 12.9926f, 7.5f, 11.75f, 7.5f)
                horizontalLineTo(11.5f)
                curveTo(11.2239f, 7.5f, 11f, 7.27614f, 11f, 7f)
                curveTo(11f, 5.34315f, 9.65685f, 4f, 8f, 4f)
                close()
                moveTo(4.03004f, 6.50733f)
                curveTo(4.27283f, 4.53062f, 5.95767f, 3f, 8f, 3f)
                curveTo(10.0423f, 3f, 11.7272f, 4.53063f, 11.97f, 6.50733f)
                curveTo(13.6623f, 6.62043f, 15f, 8.029f, 15f, 9.75f)
                curveTo(15f, 11.5449f, 13.5449f, 13f, 11.75f, 13f)
                horizontalLineTo(4.25f)
                curveTo(2.45507f, 13f, 1f, 11.5449f, 1f, 9.75f)
                curveTo(1f, 8.029f, 2.33769f, 6.62043f, 4.03004f, 6.50733f)
                close()
            }
        }.build()
        return _Cloud!!
    }

@Suppress("ObjectPropertyName")
private var _Cloud: ImageVector? = null
