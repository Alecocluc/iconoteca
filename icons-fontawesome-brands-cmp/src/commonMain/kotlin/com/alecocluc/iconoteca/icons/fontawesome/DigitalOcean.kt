package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.DigitalOcean: ImageVector
    get() {
        if (_DigitalOcean != null) {
            return _DigitalOcean!!
        }
        _DigitalOcean = ImageVector.Builder(
            name = "DigitalOcean",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(87f, 481.8f)
                lineToRelative(73.7f, 0f)
                lineToRelative(0f, -73.6f)
                lineToRelative(-73.7f, 0f)
                lineToRelative(0f, 73.6f)
                close()
                moveTo(25.4f, 346.6f)
                lineToRelative(0f, 61.6f)
                lineToRelative(61.6f, 0f)
                lineToRelative(0f, -61.6f)
                lineToRelative(-61.6f, 0f)
                close()
                moveTo(491.6f, 176.9f)
                curveTo(468.6f, 102.7f, 409.2f, 43.6f, 335f, 20.3f)
                curveTo(164.9f, -32.8f, 8f, 93.7f, 8f, 255.9f)
                lineToRelative(95.8f, 0f)
                curveToRelative(0f, -101.8f, 101f, -180.5f, 208.1f, -141.7f)
                curveToRelative(39.7f, 14.3f, 71.5f, 46.1f, 85.8f, 85.7f)
                curveToRelative(39.1f, 107f, -39.7f, 207.8f, -141.4f, 208f)
                lineToRelative(0f, 0.3f)
                lineToRelative(-0.3f, 0f)
                lineToRelative(0f, 95.8f)
                curveToRelative(162.6f, 0f, 288.8f, -156.8f, 235.6f, -327.1f)
                close()
                moveToRelative(-235.3f, 231f)
                lineToRelative(0f, -95.3f)
                lineToRelative(-95.6f, 0f)
                lineToRelative(0f, 95.6f)
                lineToRelative(95.3f, 0f)
                lineToRelative(0f, -0.3f)
                lineToRelative(0.3f, 0f)
                close()
            }
        }.build()
        return _DigitalOcean!!
    }

@Suppress("ObjectPropertyName")
private var _DigitalOcean: ImageVector? = null
