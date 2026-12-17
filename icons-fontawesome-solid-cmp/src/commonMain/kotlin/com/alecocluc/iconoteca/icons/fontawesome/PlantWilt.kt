package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PlantWilt: ImageVector
    get() {
        if (_PlantWilt != null) {
            return _PlantWilt!!
        }
        _PlantWilt = ImageVector.Builder(
            name = "PlantWilt",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(344f, -32f)
                curveToRelative(66.3f, 0f, 120f, 53.7f, 120f, 120f)
                lineToRelative(0f, 6.2f)
                curveToRelative(29.3f, 12.2f, 48f, 41.3f, 48f, 76.9f)
                curveToRelative(0f, 27.9f, -25.3f, 74.8f, -66f, 111.7f)
                curveToRelative(-3.8f, 3.5f, -8.8f, 5.3f, -14f, 5.3f)
                reflectiveCurveToRelative(-10.2f, -1.8f, -14f, -5.3f)
                curveToRelative(-40.7f, -36.8f, -66f, -83.7f, -66f, -111.7f)
                curveToRelative(0f, -35.6f, 18.7f, -64.7f, 48f, -76.9f)
                lineToRelative(0f, -6.2f)
                curveToRelative(0f, -30.9f, -25.1f, -56f, -56f, -56f)
                reflectiveCurveToRelative(-56f, 25.1f, -56f, 56f)
                lineToRelative(0f, 424f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -296f)
                curveToRelative(0f, -30.9f, -25.1f, -56f, -56f, -56f)
                reflectiveCurveToRelative(-56f, 25.1f, -56f, 56f)
                lineToRelative(0f, 38.2f)
                curveToRelative(29.3f, 12.2f, 48f, 41.3f, 48f, 76.9f)
                curveToRelative(0f, 27.9f, -25.3f, 74.8f, -66f, 111.7f)
                curveToRelative(-3.8f, 3.5f, -8.8f, 5.3f, -14f, 5.3f)
                reflectiveCurveToRelative(-10.2f, -1.8f, -14f, -5.3f)
                curveTo(25.3f, 405.9f, 0f, 359f, 0f, 331.1f)
                curveTo(0f, 295.4f, 18.7f, 266.4f, 48f, 254.2f)
                lineTo(48f, 216f)
                curveToRelative(0f, -66.3f, 53.7f, -120f, 120f, -120f)
                curveToRelative(20.2f, 0f, 39.3f, 5f, 56f, 13.8f)
                lineTo(224f, 88f)
                curveToRelative(0f, -66.3f, 53.7f, -120f, 120f, -120f)
                close()
            }
        }.build()
        return _PlantWilt!!
    }

@Suppress("ObjectPropertyName")
private var _PlantWilt: ImageVector? = null
