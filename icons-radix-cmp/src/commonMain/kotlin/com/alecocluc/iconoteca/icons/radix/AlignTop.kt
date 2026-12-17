package com.alecocluc.iconoteca.icons.radix

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Radix.AlignTop: ImageVector
    get() {
        if (_AlignTop != null) {
            return _AlignTop!!
        }
        _AlignTop = ImageVector.Builder(
            name = "AlignTop",
            defaultWidth = 15.dp,
            defaultHeight = 15.dp,
            viewportWidth = 15f,
            viewportHeight = 15f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 7.62939e-06f)
                curveTo(13.7761f, 7.82267e-06f, 14f, 0.223865f, 14f, 0.500008f)
                curveTo(14f, 0.77615f, 13.7761f, 1.00001f, 13.5f, 1.00001f)
                horizontalLineTo(9f)
                verticalLineTo(12f)
                curveTo(9f, 12.5523f, 8.55228f, 13f, 8f, 13f)
                horizontalLineTo(7f)
                curveTo(6.44772f, 13f, 6f, 12.5523f, 6f, 12f)
                verticalLineTo(1.00001f)
                horizontalLineTo(1.5f)
                curveTo(1.22386f, 1.00001f, 1f, 0.77615f, 1f, 0.500008f)
                curveTo(1f, 0.223865f, 1.22386f, 7.63946e-06f, 1.5f, 7.62939e-06f)
                horizontalLineTo(13.5f)
                close()
            }
        }.build()
        return _AlignTop!!
    }

@Suppress("ObjectPropertyName")
private var _AlignTop: ImageVector? = null
