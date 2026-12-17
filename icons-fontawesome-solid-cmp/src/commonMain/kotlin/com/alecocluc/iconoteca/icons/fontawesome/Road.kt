package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Road: ImageVector
    get() {
        if (_Road != null) {
            return _Road!!
        }
        _Road = ImageVector.Builder(
            name = "Road",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(223.9f, 32f)
                lineToRelative(-76.2f, 0f)
                curveToRelative(-29.4f, 0f, -55.1f, 20.1f, -62.1f, 48.6f)
                lineTo(1.4f, 420.5f)
                curveTo(-6.1f, 450.7f, 16.8f, 480f, 48f, 480f)
                lineToRelative(175.9f, 0f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 64f)
                lineToRelative(176.1f, 0f)
                curveToRelative(31.2f, 0f, 54.1f, -29.3f, 46.6f, -59.5f)
                lineTo(426.5f, 80.6f)
                curveTo(419.4f, 52.1f, 393.8f, 32f, 364.3f, 32f)
                lineToRelative(-76.4f, 0f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -64f)
                close()
                moveToRelative(64f, 192f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                close()
            }
        }.build()
        return _Road!!
    }

@Suppress("ObjectPropertyName")
private var _Road: ImageVector? = null
