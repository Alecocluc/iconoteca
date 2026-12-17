package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ShareNodes: ImageVector
    get() {
        if (_ShareNodes != null) {
            return _ShareNodes!!
        }
        _ShareNodes = ImageVector.Builder(
            name = "ShareNodes",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(384f, 192f)
                curveToRelative(53f, 0f, 96f, -43f, 96f, -96f)
                reflectiveCurveToRelative(-43f, -96f, -96f, -96f)
                reflectiveCurveToRelative(-96f, 43f, -96f, 96f)
                curveToRelative(0f, 5.4f, 0.5f, 10.8f, 1.3f, 16f)
                lineTo(159.6f, 184.1f)
                curveToRelative(-16.9f, -15f, -39.2f, -24.1f, -63.6f, -24.1f)
                curveToRelative(-53f, 0f, -96f, 43f, -96f, 96f)
                reflectiveCurveToRelative(43f, 96f, 96f, 96f)
                curveToRelative(24.4f, 0f, 46.6f, -9.1f, 63.6f, -24.1f)
                lineTo(289.3f, 400f)
                curveToRelative(-0.9f, 5.2f, -1.3f, 10.5f, -1.3f, 16f)
                curveToRelative(0f, 53f, 43f, 96f, 96f, 96f)
                reflectiveCurveToRelative(96f, -43f, 96f, -96f)
                reflectiveCurveToRelative(-43f, -96f, -96f, -96f)
                curveToRelative(-24.4f, 0f, -46.6f, 9.1f, -63.6f, 24.1f)
                lineTo(190.7f, 272f)
                curveToRelative(0.9f, -5.2f, 1.3f, -10.5f, 1.3f, -16f)
                reflectiveCurveToRelative(-0.5f, -10.8f, -1.3f, -16f)
                lineToRelative(129.7f, -72.1f)
                curveToRelative(16.9f, 15f, 39.2f, 24.1f, 63.6f, 24.1f)
                close()
            }
        }.build()
        return _ShareNodes!!
    }

@Suppress("ObjectPropertyName")
private var _ShareNodes: ImageVector? = null
