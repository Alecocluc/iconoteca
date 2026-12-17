package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.FacebookF: ImageVector
    get() {
        if (_FacebookF != null) {
            return _FacebookF!!
        }
        _FacebookF = ImageVector.Builder(
            name = "FacebookF",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 299.3f)
                lineToRelative(0f, 212.7f)
                lineToRelative(116f, 0f)
                lineToRelative(0f, -212.7f)
                lineToRelative(86.5f, 0f)
                lineToRelative(18f, -97.8f)
                lineToRelative(-104.5f, 0f)
                lineToRelative(0f, -34.6f)
                curveToRelative(0f, -51.7f, 20.3f, -71.5f, 72.7f, -71.5f)
                curveToRelative(16.3f, 0f, 29.4f, 0.4f, 37f, 1.2f)
                lineToRelative(0f, -88.7f)
                curveTo(291.4f, 4f, 256.4f, 0f, 236.2f, 0f)
                curveTo(129.3f, 0f, 80f, 50.5f, 80f, 159.4f)
                lineToRelative(0f, 42.1f)
                lineToRelative(-66f, 0f)
                lineToRelative(0f, 97.8f)
                lineToRelative(66f, 0f)
                close()
            }
        }.build()
        return _FacebookF!!
    }

@Suppress("ObjectPropertyName")
private var _FacebookF: ImageVector? = null
