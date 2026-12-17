package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FireFlameCurved: ImageVector
    get() {
        if (_FireFlameCurved != null) {
            return _FireFlameCurved!!
        }
        _FireFlameCurved = ImageVector.Builder(
            name = "FireFlameCurved",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(153.6f, 29.9f)
                lineToRelative(16f, -21.3f)
                curveTo(173.6f, 3.2f, 180f, 0f, 186.7f, 0f)
                curveTo(198.4f, 0f, 208f, 9.6f, 208f, 21.3f)
                lineToRelative(0f, 22.1f)
                curveToRelative(0f, 13.1f, 5.4f, 25.7f, 14.9f, 34.7f)
                lineTo(307.6f, 159f)
                curveTo(356.4f, 205.6f, 384f, 270.2f, 384f, 337.7f)
                curveTo(384f, 434f, 306f, 512f, 209.7f, 512f)
                lineTo(192f, 512f)
                curveTo(86f, 512f, 0f, 426f, 0f, 320f)
                lineToRelative(0f, -3.8f)
                curveToRelative(0f, -48.8f, 19.4f, -95.6f, 53.9f, -130.1f)
                lineToRelative(3.5f, -3.5f)
                curveToRelative(4.2f, -4.2f, 10f, -6.6f, 16f, -6.6f)
                curveToRelative(12.5f, 0f, 22.6f, 10.1f, 22.6f, 22.6f)
                lineTo(96f, 288f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                reflectiveCurveToRelative(64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -3.9f)
                curveToRelative(0f, -18f, -7.2f, -35.3f, -19.9f, -48f)
                lineToRelative(-38.6f, -38.6f)
                curveToRelative(-24f, -24f, -37.5f, -56.7f, -37.5f, -90.7f)
                curveToRelative(0f, -27.7f, 9f, -54.8f, 25.6f, -76.9f)
                close()
            }
        }.build()
        return _FireFlameCurved!!
    }

@Suppress("ObjectPropertyName")
private var _FireFlameCurved: ImageVector? = null
