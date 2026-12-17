package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Drum: ImageVector
    get() {
        if (_Drum != null) {
            return _Drum!!
        }
        _Drum = ImageVector.Builder(
            name = "Drum",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(501.2f, 76.1f)
                curveToRelative(11.1f, -7.3f, 14.2f, -22.1f, 6.9f, -33.2f)
                reflectiveCurveToRelative(-22.1f, -14.2f, -33.2f, -6.9f)
                lineTo(370.2f, 104.5f)
                curveTo(335.8f, 98.7f, 297f, 96f, 256f, 96f)
                curveTo(114.6f, 96f, 0f, 128f, 0f, 208f)
                lineTo(0f, 368f)
                curveToRelative(0f, 31.3f, 27.4f, 58.8f, 72f, 78.7f)
                lineTo(72f, 344f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 119.4f)
                curveToRelative(33f, 8.9f, 71.1f, 14.5f, 112f, 16.1f)
                lineTo(232f, 376f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 103.5f)
                curveToRelative(40.9f, -1.6f, 79f, -7.2f, 112f, -16.1f)
                lineTo(392f, 344f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 102.7f)
                curveToRelative(44.6f, -19.9f, 72f, -47.4f, 72f, -78.7f)
                lineToRelative(0f, -160f)
                curveToRelative(0f, -41.1f, -30.2f, -69.5f, -78.8f, -87.4f)
                lineToRelative(67.9f, -44.5f)
                close()
                moveTo(307.4f, 145.6f)
                lineToRelative(-64.6f, 42.3f)
                curveToRelative(-11.1f, 7.3f, -14.2f, 22.1f, -6.9f, 33.2f)
                reflectiveCurveToRelative(22.1f, 14.2f, 33.2f, 6.9f)
                lineToRelative(111.1f, -72.8f)
                curveToRelative(14.7f, 3.2f, 27.9f, 7f, 39.4f, 11.5f)
                curveToRelative(38.8f, 15.1f, 44.4f, 30.6f, 44.4f, 41.3f)
                curveToRelative(0f, 0.8f, -2.7f, 17.2f, -46f, 35.9f)
                curveToRelative(-38.9f, 16.8f, -96f, 28.1f, -162f, 28.1f)
                reflectiveCurveTo(132.9f, 260.7f, 94f, 243.9f)
                curveToRelative(-43.3f, -18.7f, -46f, -35.1f, -46f, -35.9f)
                curveToRelative(0f, -10.6f, 5.6f, -26.2f, 44.4f, -41.3f)
                curveToRelative(38.3f, -14.9f, 95.4f, -22.7f, 163.6f, -22.7f)
                curveToRelative(18f, 0f, 35.1f, 0.5f, 51.4f, 1.6f)
                close()
            }
        }.build()
        return _Drum!!
    }

@Suppress("ObjectPropertyName")
private var _Drum: ImageVector? = null
