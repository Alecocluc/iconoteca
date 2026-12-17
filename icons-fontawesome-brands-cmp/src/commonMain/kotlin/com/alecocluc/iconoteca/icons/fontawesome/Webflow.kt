package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Webflow: ImageVector
    get() {
        if (_Webflow != null) {
            return _Webflow!!
        }
        _Webflow = ImageVector.Builder(
            name = "Webflow",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(640f, 64f)
                lineToRelative(-204.2f, 399.2f)
                lineToRelative(-191.8f, 0f)
                lineToRelative(85.5f, -165.5f)
                lineToRelative(-3.8f, 0f)
                curveTo(255.1f, 389.3f, 149.9f, 449.5f, 0f, 463.2f)
                lineTo(0f, 300.1f)
                reflectiveCurveToRelative(95.9f, -5.7f, 152.3f, -64.9f)
                lineToRelative(-152.3f, 0f)
                lineToRelative(0f, -171.2f)
                lineToRelative(171.1f, 0f)
                lineToRelative(0f, 140.8f)
                lineToRelative(3.8f, 0f)
                lineToRelative(70f, -140.8f)
                lineToRelative(129.4f, 0f)
                lineToRelative(0f, 139.9f)
                lineToRelative(3.8f, 0f)
                lineToRelative(72.6f, -139.9f)
                lineToRelative(189.3f, 0f)
                close()
            }
        }.build()
        return _Webflow!!
    }

@Suppress("ObjectPropertyName")
private var _Webflow: ImageVector? = null
