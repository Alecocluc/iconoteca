package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.KickstarterK: ImageVector
    get() {
        if (_KickstarterK != null) {
            return _KickstarterK!!
        }
        _KickstarterK = ImageVector.Builder(
            name = "KickstarterK",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(356.7f, 256.2f)
                lineToRelative(40.8f, -40.5f)
                curveToRelative(42.2f, -41.9f, 42.2f, -110.3f, 0f, -152.1f)
                reflectiveCurveToRelative(-111f, -41.9f, -153.2f, 0f)
                lineTo(229.3f, 78.4f)
                curveTo(209.6f, 50.3f, 177.1f, 32f, 140.2f, 32f)
                curveTo(80.5f, 32f, 32f, 80.2f, 32f, 139.5f)
                lineToRelative(0f, 233f)
                curveToRelative(0f, 59.4f, 48.5f, 107.5f, 108.2f, 107.5f)
                curveToRelative(37.1f, 0f, 69.3f, -18.3f, 89f, -46.4f)
                lineToRelative(14.9f, 14.7f)
                curveToRelative(42.2f, 41.9f, 111f, 41.9f, 153.2f, 0f)
                reflectiveCurveToRelative(42.2f, -110.3f, 0f, -152.1f)
                lineToRelative(-40.8f, -40f)
                lineToRelative(0.1f, 0f)
                close()
            }
        }.build()
        return _KickstarterK!!
    }

@Suppress("ObjectPropertyName")
private var _KickstarterK: ImageVector? = null
