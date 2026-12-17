package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Flutter: ImageVector
    get() {
        if (_Flutter != null) {
            return _Flutter!!
        }
        _Flutter = ImageVector.Builder(
            name = "Flutter",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(429.5f, 236.3f)
                lineTo(291.7f, 374.1f)
                lineTo(429.5f, 512f)
                lineTo(272f, 512f)
                curveToRelative(-36.1f, -36.1f, -82.1f, -82.1f, -137.9f, -137.9f)
                lineToRelative(137.9f, -137.8f)
                lineToRelative(157.5f, 0f)
                close()
                moveTo(272f, 0f)
                lineTo(16f, 256f)
                lineTo(94.8f, 334.8f)
                lineTo(429.5f, 0f)
                lineTo(272f, 0f)
                close()
            }
        }.build()
        return _Flutter!!
    }

@Suppress("ObjectPropertyName")
private var _Flutter: ImageVector? = null
