package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.UltralyticsYolo: ImageVector
    get() {
        if (_UltralyticsYolo != null) {
            return _UltralyticsYolo!!
        }
        _UltralyticsYolo = ImageVector.Builder(
            name = "UltralyticsYolo",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(383.5f, 10.8f)
                curveToRelative(61.8f, -0.2f, 112.3f, 50.6f, 112.3f, 112.9f)
                curveToRelative(-0.2f, 2.7f, 0f, 0f, -0.1f, 3.3f)
                lineToRelative(0.3f, 0.3f)
                curveToRelative(-1.5f, 89.9f, -53f, 168.4f, -127.4f, 208.5f)
                lineToRelative(0f, 52.8f)
                curveToRelative(0f, 62.6f, -51.1f, 113.5f, -113.7f, 112.9f)
                curveToRelative(-62f, -0.6f, -111.4f, -52.2f, -111.4f, -114.3f)
                lineToRelative(0f, -51.2f)
                curveToRelative(-40.7f, -21.9f, -74.5f, -55.2f, -97f, -95.6f)
                curveToRelative(23.2f, 16.5f, 51.7f, 26f, 82f, 25.9f)
                curveToRelative(78.6f, -0.2f, 142.2f, -64f, 142.3f, -142.5f)
                curveToRelative(0.1f, -62.3f, 50.5f, -112.7f, 112.9f, -112.9f)
                close()
                moveToRelative(-255f, 225.8f)
                arcToRelative(112.9f, 112.9f, 0f, true, true, 0f, -225.8f)
                arcToRelative(112.9f, 112.9f, 0f, true, true, 0f, 225.8f)
                close()
            }
        }.build()
        return _UltralyticsYolo!!
    }

@Suppress("ObjectPropertyName")
private var _UltralyticsYolo: ImageVector? = null
