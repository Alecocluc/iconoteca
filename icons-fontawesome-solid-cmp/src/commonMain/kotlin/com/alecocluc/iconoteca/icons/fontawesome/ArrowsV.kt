package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ArrowsV: ImageVector
    get() {
        if (_ArrowsV != null) {
            return _ArrowsV!!
        }
        _ArrowsV = ImageVector.Builder(
            name = "ArrowsV",
            defaultWidth = 256.dp,
            defaultHeight = 512.dp,
            viewportWidth = 256f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150.6f, -22.6f)
                curveToRelative(-12.5f, -12.5f, -32.8f, -12.5f, -45.3f, 0f)
                lineToRelative(-96f, 96f)
                curveToRelative(-12.5f, 12.5f, -12.5f, 32.8f, 0f, 45.3f)
                reflectiveCurveToRelative(32.8f, 12.5f, 45.3f, 0f)
                lineTo(96f, 77.3f)
                lineTo(96f, 434.7f)
                lineTo(54.6f, 393.4f)
                curveToRelative(-12.5f, -12.5f, -32.8f, -12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, 32.8f, 0f, 45.3f)
                lineToRelative(96f, 96f)
                curveToRelative(6f, 6f, 14.1f, 9.4f, 22.6f, 9.4f)
                reflectiveCurveToRelative(16.6f, -3.4f, 22.6f, -9.4f)
                lineToRelative(96f, -96f)
                curveToRelative(12.5f, -12.5f, 12.5f, -32.8f, 0f, -45.3f)
                reflectiveCurveToRelative(-32.8f, -12.5f, -45.3f, 0f)
                lineToRelative(-41.4f, 41.4f)
                lineToRelative(0f, -357.5f)
                lineToRelative(41.4f, 41.4f)
                curveToRelative(12.5f, 12.5f, 32.8f, 12.5f, 45.3f, 0f)
                reflectiveCurveToRelative(12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(-96f, -96f)
                close()
            }
        }.build()
        return _ArrowsV!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsV: ImageVector? = null
