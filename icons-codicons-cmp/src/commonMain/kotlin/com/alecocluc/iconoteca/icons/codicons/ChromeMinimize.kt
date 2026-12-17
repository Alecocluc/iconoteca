package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.ChromeMinimize: ImageVector
    get() {
        if (_ChromeMinimize != null) {
            return _ChromeMinimize!!
        }
        _ChromeMinimize = ImageVector.Builder(
            name = "ChromeMinimize",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 7.5f)
                curveTo(3f, 7.22386f, 3.22386f, 7f, 3.5f, 7f)
                horizontalLineTo(12.5f)
                curveTo(12.7761f, 7f, 13f, 7.22386f, 13f, 7.5f)
                curveTo(13f, 7.77614f, 12.7761f, 8f, 12.5f, 8f)
                horizontalLineTo(3.5f)
                curveTo(3.22386f, 8f, 3f, 7.77614f, 3f, 7.5f)
                close()
            }
        }.build()
        return _ChromeMinimize!!
    }

@Suppress("ObjectPropertyName")
private var _ChromeMinimize: ImageVector? = null
