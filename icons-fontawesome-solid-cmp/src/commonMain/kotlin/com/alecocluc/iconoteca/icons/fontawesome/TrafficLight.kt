package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TrafficLight: ImageVector
    get() {
        if (_TrafficLight != null) {
            return _TrafficLight!!
        }
        _TrafficLight = ImageVector.Builder(
            name = "TrafficLight",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, -32f)
                curveTo(28.7f, -32f, 0f, -3.3f, 0f, 32f)
                lineTo(0f, 384f)
                curveToRelative(0f, 88.4f, 71.6f, 160f, 160f, 160f)
                reflectiveCurveToRelative(160f, -71.6f, 160f, -160f)
                lineToRelative(0f, -352f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, -32f)
                close()
                moveToRelative(96f, 392f)
                curveToRelative(30.9f, 0f, 56f, 25.1f, 56f, 56f)
                reflectiveCurveToRelative(-25.1f, 56f, -56f, 56f)
                reflectiveCurveToRelative(-56f, -25.1f, -56f, -56f)
                reflectiveCurveToRelative(25.1f, -56f, 56f, -56f)
                close()
                moveToRelative(56f, -104f)
                arcToRelative(56f, 56f, 0f, true, true, -112f, 0f)
                arcToRelative(56f, 56f, 0f, true, true, 112f, 0f)
                close()
                moveTo(160f, 152f)
                arcToRelative(56f, 56f, 0f, true, true, 0f, -112f)
                arcToRelative(56f, 56f, 0f, true, true, 0f, 112f)
                close()
            }
        }.build()
        return _TrafficLight!!
    }

@Suppress("ObjectPropertyName")
private var _TrafficLight: ImageVector? = null
