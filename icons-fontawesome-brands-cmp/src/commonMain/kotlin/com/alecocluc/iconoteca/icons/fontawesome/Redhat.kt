package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Redhat: ImageVector
    get() {
        if (_Redhat != null) {
            return _Redhat!!
        }
        _Redhat = ImageVector.Builder(
            name = "Redhat",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(341.5f, 285.6f)
                curveToRelative(33.7f, 0f, 82.3f, -6.9f, 82.3f, -47f)
                curveToRelative(0.2f, -6.7f, 0.9f, -1.8f, -20.9f, -96.2f)
                curveToRelative(-4.6f, -19.1f, -8.7f, -27.8f, -42.3f, -44.6f)
                curveToRelative(-26.1f, -13.3f, -82.9f, -35.4f, -99.7f, -35.4f)
                curveToRelative(-15.7f, 0f, -20.2f, 20.2f, -38.9f, 20.2f)
                curveToRelative(-18f, 0f, -31.3f, -15.1f, -48.1f, -15.1f)
                curveToRelative(-16.1f, 0f, -26.7f, 11f, -34.8f, 33.6f)
                curveToRelative(-27.5f, 77.6f, -26.3f, 74.3f, -26.1f, 78.3f)
                curveToRelative(0f, 24.8f, 97.6f, 106.1f, 228.5f, 106.1f)
                close()
                moveTo(429f, 254.8f)
                curveToRelative(4.7f, 22f, 4.7f, 24.3f, 4.7f, 27.2f)
                curveToRelative(0f, 37.7f, -42.3f, 58.6f, -98f, 58.6f)
                curveToRelative(-125.7f, 0.1f, -235.9f, -73.6f, -235.9f, -122.3f)
                curveToRelative(0f, -6.8f, 1.4f, -13.5f, 4.1f, -19.7f)
                curveToRelative(-45.2f, 2.3f, -103.8f, 10.3f, -103.8f, 62f)
                curveToRelative(0f, 84.7f, 200.6f, 189f, 359.5f, 189f)
                curveToRelative(121.8f, 0f, 152.5f, -55.1f, 152.5f, -98.6f)
                curveToRelative(0f, -34.2f, -29.6f, -73f, -82.9f, -96.2f)
                close()
            }
        }.build()
        return _Redhat!!
    }

@Suppress("ObjectPropertyName")
private var _Redhat: ImageVector? = null
