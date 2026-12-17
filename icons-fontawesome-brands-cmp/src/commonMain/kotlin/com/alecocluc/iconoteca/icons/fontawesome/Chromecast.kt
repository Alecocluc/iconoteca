package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Chromecast: ImageVector
    get() {
        if (_Chromecast != null) {
            return _Chromecast!!
        }
        _Chromecast = ImageVector.Builder(
            name = "Chromecast",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 64f)
                lineTo(64.2f, 64f)
                curveToRelative(-23.6f, 0f, -42.7f, 19.1f, -42.7f, 42.7f)
                lineToRelative(0f, 63.9f)
                lineToRelative(42.7f, 0f)
                lineToRelative(0f, -63.9f)
                lineToRelative(383.8f, 0f)
                lineToRelative(0f, 298.6f)
                lineToRelative(-149.2f, 0f)
                lineToRelative(0f, 42.7f)
                lineToRelative(149.4f, 0f)
                curveToRelative(23.6f, 0f, 42.7f, -19.1f, 42.7f, -42.7f)
                lineToRelative(0f, -298.6f)
                curveTo(490.9f, 83.1f, 471.6f, 64f, 448f, 64f)
                close()
                moveTo(21.5f, 383.6f)
                lineToRelative(0f, 63.9f)
                lineToRelative(63.9f, 0f)
                curveToRelative(0f, -35.3f, -28.6f, -63.9f, -63.9f, -63.9f)
                close()
                moveToRelative(0f, -85f)
                lineToRelative(0f, 42.4f)
                curveToRelative(58.9f, 0f, 106.6f, 48.1f, 106.6f, 107f)
                lineToRelative(42.7f, 0f)
                curveToRelative(0.1f, -82.4f, -66.9f, -149.3f, -149.3f, -149.4f)
                close()
                moveTo(213.6f, 448f)
                lineToRelative(42.7f, 0f)
                curveTo(255.8f, 318.5f, 151f, 213.7f, 21.5f, 213.4f)
                lineToRelative(0f, 42.4f)
                curveToRelative(106f, -0.2f, 192f, 86.2f, 192.1f, 192.2f)
                close()
            }
        }.build()
        return _Chromecast!!
    }

@Suppress("ObjectPropertyName")
private var _Chromecast: ImageVector? = null
