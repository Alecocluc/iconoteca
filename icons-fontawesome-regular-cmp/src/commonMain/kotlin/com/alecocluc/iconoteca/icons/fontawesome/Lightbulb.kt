package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.Lightbulb: ImageVector
    get() {
        if (_Lightbulb != null) {
            return _Lightbulb!!
        }
        _Lightbulb = ImageVector.Builder(
            name = "Lightbulb",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(296.5f, 291.1f)
                curveTo(321f, 265.2f, 336f, 230.4f, 336f, 192f)
                curveTo(336f, 112.5f, 271.5f, 48f, 192f, 48f)
                reflectiveCurveTo(48f, 112.5f, 48f, 192f)
                curveToRelative(0f, 38.4f, 15f, 73.2f, 39.5f, 99.1f)
                curveToRelative(21.3f, 22.4f, 44.9f, 54f, 53.3f, 92.9f)
                lineToRelative(102.4f, 0f)
                curveToRelative(8.4f, -39f, 32f, -70.5f, 53.3f, -92.9f)
                close()
                moveToRelative(34.8f, 33f)
                curveTo(307.7f, 349f, 288f, 379.4f, 288f, 413.7f)
                lineToRelative(0f, 18.3f)
                curveToRelative(0f, 44.2f, -35.8f, 80f, -80f, 80f)
                lineToRelative(-32f, 0f)
                curveToRelative(-44.2f, 0f, -80f, -35.8f, -80f, -80f)
                lineToRelative(0f, -18.3f)
                curveTo(96f, 379.4f, 76.3f, 349f, 52.7f, 324.1f)
                curveTo(20f, 289.7f, 0f, 243.2f, 0f, 192f)
                curveTo(0f, 86f, 86f, 0f, 192f, 0f)
                reflectiveCurveTo(384f, 86f, 384f, 192f)
                curveToRelative(0f, 51.2f, -20f, 97.7f, -52.7f, 132.1f)
                close()
                moveTo(144f, 184f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                curveToRelative(0f, -48.6f, 39.4f, -88f, 88f, -88f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                curveToRelative(-22.1f, 0f, -40f, 17.9f, -40f, 40f)
                close()
            }
        }.build()
        return _Lightbulb!!
    }

@Suppress("ObjectPropertyName")
private var _Lightbulb: ImageVector? = null
