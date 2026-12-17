package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.YoutubeShorts: ImageVector
    get() {
        if (_YoutubeShorts != null) {
            return _YoutubeShorts!!
        }
        _YoutubeShorts = ImageVector.Builder(
            name = "YoutubeShorts",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(416.1f, 52.3f)
                curveToRelative(-25.4f, -47.8f, -85.2f, -66.1f, -133.5f, -41f)
                lineTo(70.9f, 122.5f)
                curveToRelative(-48.3f, 25.2f, -66.8f, 84.3f, -41.4f, 132.1f)
                curveToRelative(17.1f, 32.1f, 49.7f, 50.9f, 83.9f, 52.2f)
                lineTo(73.7f, 327.7f)
                curveTo(25.4f, 352.8f, 6.8f, 412f, 32.2f, 459.8f)
                reflectiveCurveToRelative(85.2f, 66.1f, 133.5f, 41f)
                lineTo(377.5f, 389.5f)
                curveToRelative(48.3f, -25.2f, 66.8f, -84.3f, 41.4f, -132.1f)
                curveToRelative(-17.1f, -32.1f, -49.7f, -50.9f, -83.9f, -52.2f)
                lineToRelative(39.7f, -20.9f)
                curveTo(423f, 159.2f, 441.5f, 100f, 416.1f, 52.3f)
                close()
                moveTo(296.5f, 256.3f)
                lineToRelative(-128.2f, 78.7f)
                lineToRelative(0f, -157.9f)
                lineToRelative(128.2f, 79.1f)
                close()
            }
        }.build()
        return _YoutubeShorts!!
    }

@Suppress("ObjectPropertyName")
private var _YoutubeShorts: ImageVector? = null
