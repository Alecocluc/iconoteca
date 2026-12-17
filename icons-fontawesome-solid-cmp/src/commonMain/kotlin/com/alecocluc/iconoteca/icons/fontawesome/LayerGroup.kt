package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.LayerGroup: ImageVector
    get() {
        if (_LayerGroup != null) {
            return _LayerGroup!!
        }
        _LayerGroup = ImageVector.Builder(
            name = "LayerGroup",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232.5f, 5.2f)
                curveToRelative(14.9f, -6.9f, 32.1f, -6.9f, 47f, 0f)
                lineToRelative(218.6f, 101f)
                curveToRelative(8.5f, 3.9f, 13.9f, 12.4f, 13.9f, 21.8f)
                reflectiveCurveToRelative(-5.4f, 17.9f, -13.9f, 21.8f)
                lineToRelative(-218.6f, 101f)
                curveToRelative(-14.9f, 6.9f, -32.1f, 6.9f, -47f, 0f)
                lineTo(13.9f, 149.8f)
                curveTo(5.4f, 145.8f, 0f, 137.3f, 0f, 128f)
                reflectiveCurveToRelative(5.4f, -17.9f, 13.9f, -21.8f)
                lineTo(232.5f, 5.2f)
                close()
                moveTo(48.1f, 218.4f)
                lineToRelative(164.3f, 75.9f)
                curveToRelative(27.7f, 12.8f, 59.6f, 12.8f, 87.3f, 0f)
                lineToRelative(164.3f, -75.9f)
                lineToRelative(34.1f, 15.8f)
                curveToRelative(8.5f, 3.9f, 13.9f, 12.4f, 13.9f, 21.8f)
                reflectiveCurveToRelative(-5.4f, 17.9f, -13.9f, 21.8f)
                lineToRelative(-218.6f, 101f)
                curveToRelative(-14.9f, 6.9f, -32.1f, 6.9f, -47f, 0f)
                lineTo(13.9f, 277.8f)
                curveTo(5.4f, 273.8f, 0f, 265.3f, 0f, 256f)
                reflectiveCurveToRelative(5.4f, -17.9f, 13.9f, -21.8f)
                lineToRelative(34.1f, -15.8f)
                close()
                moveTo(13.9f, 362.2f)
                lineToRelative(34.1f, -15.8f)
                lineToRelative(164.3f, 75.9f)
                curveToRelative(27.7f, 12.8f, 59.6f, 12.8f, 87.3f, 0f)
                lineToRelative(164.3f, -75.9f)
                lineToRelative(34.1f, 15.8f)
                curveToRelative(8.5f, 3.9f, 13.9f, 12.4f, 13.9f, 21.8f)
                reflectiveCurveToRelative(-5.4f, 17.9f, -13.9f, 21.8f)
                lineToRelative(-218.6f, 101f)
                curveToRelative(-14.9f, 6.9f, -32.1f, 6.9f, -47f, 0f)
                lineTo(13.9f, 405.8f)
                curveTo(5.4f, 401.8f, 0f, 393.3f, 0f, 384f)
                reflectiveCurveToRelative(5.4f, -17.9f, 13.9f, -21.8f)
                close()
            }
        }.build()
        return _LayerGroup!!
    }

@Suppress("ObjectPropertyName")
private var _LayerGroup: ImageVector? = null
