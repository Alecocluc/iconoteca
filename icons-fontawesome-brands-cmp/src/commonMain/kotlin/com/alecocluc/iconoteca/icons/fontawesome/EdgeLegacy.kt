package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.EdgeLegacy: ImageVector
    get() {
        if (_EdgeLegacy != null) {
            return _EdgeLegacy!!
        }
        _EdgeLegacy = ImageVector.Builder(
            name = "EdgeLegacy",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(-6f, 228.2f)
                lineToRelative(0.4f, -0.5f)
                curveToRelative(0f, 0.2f, 0f, 0.3f, -0.1f, 0.5f)
                lineToRelative(-0.3f, 0f)
                close()
                moveToRelative(460.6f, 15.5f)
                curveToRelative(0f, -44f, -7.8f, -84.5f, -28.8f, -122.4f)
                curveToRelative(-41f, -73.4f, -113.6f, -113.3f, -198.6f, -113.3f)
                curveToRelative(-139.9f, -0.3f, -218.3f, 105.2f, -232.8f, 219.7f)
                curveToRelative(42.4f, -61.3f, 117.1f, -121.4f, 220.4f, -125f)
                curveToRelative(0f, 0f, 109.7f, 0f, 99.4f, 105f)
                lineToRelative(-175.8f, 0f)
                curveToRelative(6.4f, -37.4f, 18.5f, -59f, 34.3f, -78.9f)
                curveToRelative(-75f, 34.9f, -121.8f, 96.1f, -120.8f, 188.3f)
                curveToRelative(0.8f, 71.5f, 50.1f, 144.8f, 120.8f, 172f)
                curveToRelative(83.4f, 31.8f, 192.8f, 7.2f, 240.1f, -21.3f)
                lineToRelative(0f, -104.4f)
                curveToRelative(-80.9f, 56.5f, -270.9f, 60.9f, -272.3f, -67.6f)
                lineToRelative(314.1f, 0f)
                lineToRelative(0f, -52.1f)
                close()
            }
        }.build()
        return _EdgeLegacy!!
    }

@Suppress("ObjectPropertyName")
private var _EdgeLegacy: ImageVector? = null
