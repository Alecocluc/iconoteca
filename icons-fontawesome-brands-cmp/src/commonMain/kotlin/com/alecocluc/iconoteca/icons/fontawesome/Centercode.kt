package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Centercode: ImageVector
    get() {
        if (_Centercode != null) {
            return _Centercode!!
        }
        _Centercode = ImageVector.Builder(
            name = "Centercode",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(201.8f, 254.8f)
                arcToRelative(64.1f, 64.1f, 0f, true, true, 127.4f, 13.8f)
                arcToRelative(64.1f, 64.1f, 0f, true, true, -127.4f, -13.8f)
                close()
                moveToRelative(41.6f, 248.9f)
                curveTo(96.7f, 496f, -8.2f, 365.5f, 10.1f, 224.3f)
                curveTo(21.3f, 137.7f, 75.9f, 67.4f, 149.2f, 32.3f)
                curveTo(310.2f, -44.8f, 498.9f, 69.7f, 503.9f, 248.9f)
                curveTo(508f, 395.9f, 385.5f, 511.1f, 243.4f, 503.7f)
                close()
                moveToRelative(179.9f, -180f)
                curveToRelative(27.9f, -118f, -160.5f, -205.9f, -237.2f, -234.2f)
                curveToRelative(-57.5f, 56.3f, -69.1f, 188.6f, -33.8f, 344.4f)
                curveToRelative(68.8f, 15.8f, 169.1f, -26.4f, 271f, -110.2f)
                close()
            }
        }.build()
        return _Centercode!!
    }

@Suppress("ObjectPropertyName")
private var _Centercode: ImageVector? = null
