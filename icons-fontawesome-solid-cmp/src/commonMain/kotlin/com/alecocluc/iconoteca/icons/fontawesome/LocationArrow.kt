package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.LocationArrow: ImageVector
    get() {
        if (_LocationArrow != null) {
            return _LocationArrow!!
        }
        _LocationArrow = ImageVector.Builder(
            name = "LocationArrow",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(477.9f, 75.5f)
                curveToRelative(4.5f, -11.8f, 1.7f, -25.2f, -7.2f, -34.1f)
                reflectiveCurveToRelative(-22.3f, -11.8f, -34.1f, -7.2f)
                lineToRelative(-416f, 160f)
                curveTo(7.9f, 199f, -0.3f, 211.2f, 0f, 224.7f)
                reflectiveCurveToRelative(9.1f, 25.4f, 21.9f, 29.6f)
                lineToRelative(176.8f, 58.9f)
                lineToRelative(58.9f, 176.8f)
                curveToRelative(4.3f, 12.8f, 16.1f, 21.6f, 29.6f, 21.9f)
                reflectiveCurveToRelative(25.7f, -7.9f, 30.6f, -20.5f)
                lineToRelative(160f, -416f)
                close()
            }
        }.build()
        return _LocationArrow!!
    }

@Suppress("ObjectPropertyName")
private var _LocationArrow: ImageVector? = null
