package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Markdown: ImageVector
    get() {
        if (_Markdown != null) {
            return _Markdown!!
        }
        _Markdown = ImageVector.Builder(
            name = "Markdown",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(593.8f, 59.1f)
                lineToRelative(-547.6f, 0f)
                curveTo(20.7f, 59.1f, 0f, 79.8f, 0f, 105.2f)
                lineTo(0f, 406.7f)
                curveToRelative(0f, 25.5f, 20.7f, 46.2f, 46.2f, 46.2f)
                lineToRelative(547.7f, 0f)
                curveToRelative(25.5f, 0f, 46.2f, -20.7f, 46.1f, -46.1f)
                lineToRelative(0f, -301.6f)
                curveToRelative(0f, -25.4f, -20.7f, -46.1f, -46.2f, -46.1f)
                close()
                moveTo(338.5f, 360.6f)
                lineToRelative(-61.5f, 0f)
                lineToRelative(0f, -120f)
                lineToRelative(-61.5f, 76.9f)
                lineToRelative(-61.5f, -76.9f)
                lineToRelative(0f, 120f)
                lineToRelative(-61.7f, 0f)
                lineToRelative(0f, -209.2f)
                lineToRelative(61.5f, 0f)
                lineToRelative(61.5f, 76.9f)
                lineToRelative(61.5f, -76.9f)
                lineToRelative(61.5f, 0f)
                lineToRelative(0f, 209.2f)
                lineToRelative(0.2f, 0f)
                close()
                moveToRelative(135.3f, 3.1f)
                lineToRelative(-92.3f, -107.7f)
                lineToRelative(61.5f, 0f)
                lineToRelative(0f, -104.6f)
                lineToRelative(61.5f, 0f)
                lineToRelative(0f, 104.6f)
                lineToRelative(61.5f, 0f)
                lineToRelative(-92.2f, 107.7f)
                close()
            }
        }.build()
        return _Markdown!!
    }

@Suppress("ObjectPropertyName")
private var _Markdown: ImageVector? = null
