package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Mastodon: ImageVector
    get() {
        if (_Mastodon != null) {
            return _Mastodon!!
        }
        _Mastodon = ImageVector.Builder(
            name = "Mastodon",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(433f, 179.1f)
                curveToRelative(0f, -97.2f, -63.7f, -125.7f, -63.7f, -125.7f)
                curveToRelative(-62.5f, -28.7f, -228.6f, -28.4f, -290.5f, 0f)
                curveToRelative(0f, 0f, -63.7f, 28.5f, -63.7f, 125.7f)
                curveToRelative(0f, 115.7f, -6.6f, 259.4f, 105.6f, 289.1f)
                curveToRelative(40.5f, 10.7f, 75.3f, 13f, 103.3f, 11.4f)
                curveToRelative(50.8f, -2.8f, 79.3f, -18.1f, 79.3f, -18.1f)
                lineToRelative(-1.7f, -36.9f)
                reflectiveCurveToRelative(-36.3f, 11.4f, -77.1f, 10.1f)
                curveToRelative(-40.4f, -1.4f, -83f, -4.4f, -89.6f, -54f)
                curveToRelative(-0.6f, -4.6f, -0.9f, -9.3f, -0.9f, -13.9f)
                curveToRelative(85.6f, 20.9f, 158.7f, 9.1f, 178.7f, 6.7f)
                curveToRelative(56.1f, -6.7f, 105f, -41.3f, 111.2f, -72.9f)
                curveToRelative(9.8f, -49.8f, 9f, -121.5f, 9f, -121.5f)
                close()
                moveTo(357.9f, 304.3f)
                lineToRelative(-46.6f, 0f)
                lineToRelative(0f, -114.2f)
                curveToRelative(0f, -49.7f, -64f, -51.6f, -64f, 6.9f)
                lineToRelative(0f, 62.5f)
                lineToRelative(-46.3f, 0f)
                lineToRelative(0f, -62.5f)
                curveToRelative(0f, -58.5f, -64f, -56.6f, -64f, -6.9f)
                lineToRelative(0f, 114.2f)
                lineToRelative(-46.7f, 0f)
                curveToRelative(0f, -122.1f, -5.2f, -147.9f, 18.4f, -175f)
                curveToRelative(25.9f, -28.9f, 79.8f, -30.8f, 103.8f, 6.1f)
                lineToRelative(11.6f, 19.5f)
                lineToRelative(11.6f, -19.5f)
                curveToRelative(24.1f, -37.1f, 78.1f, -34.8f, 103.8f, -6.1f)
                curveToRelative(23.7f, 27.3f, 18.4f, 53f, 18.4f, 175f)
                lineToRelative(0f, 0f)
                close()
            }
        }.build()
        return _Mastodon!!
    }

@Suppress("ObjectPropertyName")
private var _Mastodon: ImageVector? = null
