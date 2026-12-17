package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Patreon: ImageVector
    get() {
        if (_Patreon != null) {
            return _Patreon!!
        }
        _Patreon = ImageVector.Builder(
            name = "Patreon",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(490f, 153.8f)
                curveToRelative(-0.1f, -65.4f, -51f, -119f, -110.7f, -138.3f)
                curveToRelative(-74.2f, -24f, -172f, -20.5f, -242.9f, 12.9f)
                curveToRelative(-85.8f, 40.5f, -112.8f, 129.3f, -113.8f, 217.8f)
                curveToRelative(-0.8f, 72.8f, 6.4f, 264.4f, 114.6f, 265.8f)
                curveToRelative(80.3f, 1f, 92.3f, -102.5f, 129.5f, -152.3f)
                curveToRelative(26.4f, -35.5f, 60.5f, -45.5f, 102.4f, -55.9f)
                curveToRelative(72f, -17.8f, 121.1f, -74.7f, 121f, -150f)
                lineToRelative(-0.1f, 0f)
                close()
            }
        }.build()
        return _Patreon!!
    }

@Suppress("ObjectPropertyName")
private var _Patreon: ImageVector? = null
