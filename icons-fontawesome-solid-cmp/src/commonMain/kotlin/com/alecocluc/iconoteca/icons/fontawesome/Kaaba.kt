package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Kaaba: ImageVector
    get() {
        if (_Kaaba != null) {
            return _Kaaba!!
        }
        _Kaaba = ImageVector.Builder(
            name = "Kaaba",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 51.3f)
                lineTo(92.8f, 112.4f)
                lineTo(247.5f, 171.1f)
                curveToRelative(5.5f, 2.1f, 11.5f, 2.1f, 17f, 0f)
                lineTo(419.2f, 112.4f)
                lineTo(256f, 51.3f)
                close()
                moveTo(0f, 129.3f)
                curveToRelative(0f, -20f, 12.4f, -37.9f, 31.1f, -44.9f)
                lineToRelative(208f, -78f)
                curveToRelative(10.9f, -4.1f, 22.8f, -4.1f, 33.7f, 0f)
                lineToRelative(208f, 78f)
                curveToRelative(18.7f, 7f, 31.1f, 24.9f, 31.1f, 44.9f)
                lineToRelative(0f, 36f)
                lineToRelative(-253.2f, 96f)
                curveToRelative(-1.8f, 0.7f, -3.8f, 0.7f, -5.7f, 0f)
                lineToRelative(-253.2f, -96f)
                lineToRelative(0f, -36f)
                close()
                moveToRelative(0f, 140f)
                lineToRelative(0f, -52.7f)
                lineToRelative(236.1f, 89.6f)
                curveToRelative(12.8f, 4.9f, 26.9f, 4.9f, 39.7f, 0f)
                lineToRelative(236.1f, -89.6f)
                lineToRelative(0f, 52.7f)
                lineToRelative(-128f, 48.6f)
                lineToRelative(0f, 51.3f)
                lineToRelative(128f, -48.6f)
                lineToRelative(0f, 62.2f)
                curveToRelative(0f, 20f, -12.4f, 37.9f, -31.1f, 44.9f)
                lineToRelative(-208f, 78f)
                curveToRelative(-10.9f, 4.1f, -22.8f, 4.1f, -33.7f, 0f)
                lineToRelative(-208f, -78f)
                curveTo(12.4f, 420.7f, 0f, 402.7f, 0f, 382.7f)
                lineToRelative(0f, -62.2f)
                lineToRelative(128f, 48.6f)
                lineToRelative(0f, -51.3f)
                lineToRelative(-128f, -48.6f)
                close()
                moveTo(236.1f, 410.1f)
                curveToRelative(12.8f, 4.9f, 26.9f, 4.9f, 39.7f, 0f)
                lineToRelative(60.1f, -22.8f)
                lineToRelative(0f, -51.3f)
                lineToRelative(-77.2f, 29.3f)
                curveToRelative(-1.8f, 0.7f, -3.8f, 0.7f, -5.7f, 0f)
                lineToRelative(-77.2f, -29.3f)
                lineToRelative(0f, 51.3f)
                lineToRelative(60.1f, 22.8f)
                close()
            }
        }.build()
        return _Kaaba!!
    }

@Suppress("ObjectPropertyName")
private var _Kaaba: ImageVector? = null
