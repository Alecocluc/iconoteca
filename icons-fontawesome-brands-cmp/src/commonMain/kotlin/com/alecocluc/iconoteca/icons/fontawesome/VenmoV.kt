package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.VenmoV: ImageVector
    get() {
        if (_VenmoV != null) {
            return _VenmoV!!
        }
        _VenmoV = ImageVector.Builder(
            name = "VenmoV",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(466.5f, 14.8f)
                curveToRelative(17.4f, 28.7f, 25.3f, 58.2f, 25.3f, 95.5f)
                curveToRelative(0f, 119f, -101.9f, 273.5f, -184.7f, 382.1f)
                lineToRelative(-188.9f, 0f)
                lineToRelative(-75.8f, -451.5f)
                lineToRelative(165.4f, -15.7f)
                lineToRelative(40.1f, 321.3f)
                curveToRelative(37.4f, -60.8f, 83.6f, -156.3f, 83.6f, -221.4f)
                curveToRelative(0f, -35.6f, -6.1f, -59.9f, -15.7f, -79.9f)
                lineTo(466.5f, 14.8f)
                close()
            }
        }.build()
        return _VenmoV!!
    }

@Suppress("ObjectPropertyName")
private var _VenmoV: ImageVector? = null
