package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Affiliatetheme: ImageVector
    get() {
        if (_Affiliatetheme != null) {
            return _Affiliatetheme!!
        }
        _Affiliatetheme = ImageVector.Builder(
            name = "Affiliatetheme",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(159.7f, 237.4f)
                curveTo(108.4f, 308.3f, 43.1f, 348.2f, 14f, 326.6f)
                curveTo(-15.2f, 304.9f, 2.8f, 230f, 54.2f, 159.1f)
                curveTo(105.5f, 88.2f, 170.8f, 48.3f, 199.9f, 69.9f)
                reflectiveCurveToRelative(11.1f, 96.6f, -40.2f, 167.5f)
                close()
                moveToRelative(351.2f, -57.3f)
                curveToRelative(-73.8f, 123.4f, -191.9f, 187.7f, -264.5f, 143.6f)
                curveToRelative(-25f, -15.2f, -41.3f, -41.2f, -49f, -73.8f)
                curveToRelative(-33.6f, 64.8f, -92.8f, 113.8f, -164.1f, 133.2f)
                curveToRelative(49.8f, 59.3f, 124.1f, 96.9f, 207f, 96.9f)
                curveToRelative(150f, 0f, 271.6f, -123.1f, 271.6f, -274.9f)
                curveToRelative(0.1f, -8.5f, -0.3f, -16.8f, -1f, -25f)
                close()
            }
        }.build()
        return _Affiliatetheme!!
    }

@Suppress("ObjectPropertyName")
private var _Affiliatetheme: ImageVector? = null
