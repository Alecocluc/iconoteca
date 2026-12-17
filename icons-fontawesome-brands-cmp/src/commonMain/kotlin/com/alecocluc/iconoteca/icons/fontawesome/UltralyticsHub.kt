package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.UltralyticsHub: ImageVector
    get() {
        if (_UltralyticsHub != null) {
            return _UltralyticsHub!!
        }
        _UltralyticsHub = ImageVector.Builder(
            name = "UltralyticsHub",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(130.4f, 16f)
                curveToRelative(60.9f, 0f, 110.4f, 49.5f, 110.4f, 110.4f)
                lineToRelative(0f, 24.9f)
                curveToRelative(4.8f, -0.7f, 9.7f, -1f, 14.6f, -1f)
                curveToRelative(88.1f, -0.2f, 165.1f, 49f, 205.4f, 121.2f)
                curveToRelative(-22.8f, -16.2f, -50.7f, -25.4f, -80.4f, -25.3f)
                curveToRelative(-77.1f, 0.2f, -139.5f, 62.6f, -139.6f, 139.4f)
                curveToRelative(-0.1f, 60.9f, -49.5f, 110.3f, -110.7f, 110.5f)
                curveToRelative(-60.6f, 0.2f, -110.2f, -49.5f, -110.2f, -110.5f)
                curveToRelative(0.2f, -2.6f, 0f, 0f, 0.1f, -3.2f)
                lineToRelative(0f, -256f)
                curveTo(20.1f, 65.5f, 69.5f, 16f, 130.4f, 16f)
                close()
                moveTo(380.3f, 496f)
                arcToRelative(110.4f, 110.4f, 0f, true, true, 0f, -220.9f)
                arcToRelative(110.4f, 110.4f, 0f, true, true, 0f, 220.9f)
                close()
            }
        }.build()
        return _UltralyticsHub!!
    }

@Suppress("ObjectPropertyName")
private var _UltralyticsHub: ImageVector? = null
