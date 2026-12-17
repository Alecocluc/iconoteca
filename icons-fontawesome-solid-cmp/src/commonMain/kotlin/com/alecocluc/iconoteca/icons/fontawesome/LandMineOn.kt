package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.LandMineOn: ImageVector
    get() {
        if (_LandMineOn != null) {
            return _LandMineOn!!
        }
        _LandMineOn = ImageVector.Builder(
            name = "LandMineOn",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(312f, 0f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineTo(264f, 0f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                close()
                moveTo(160f, 288f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(192f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 32f)
                lineToRelative(80f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineTo(80f, 512f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                lineToRelative(80f, 0f)
                lineToRelative(0f, -32f)
                close()
                moveTo(12f, 114.7f)
                curveToRelative(7.4f, -11f, 22.3f, -14f, 33.3f, -6.7f)
                lineToRelative(96f, 64f)
                curveToRelative(11f, 7.4f, 14f, 22.3f, 6.7f, 33.3f)
                reflectiveCurveToRelative(-22.3f, 14f, -33.3f, 6.7f)
                lineToRelative(-96f, -64f)
                curveToRelative(-11f, -7.4f, -14f, -22.3f, -6.7f, -33.3f)
                close()
                moveTo(530.7f, 108f)
                curveToRelative(11f, -7.4f, 25.9f, -4.4f, 33.3f, 6.7f)
                reflectiveCurveToRelative(4.4f, 25.9f, -6.7f, 33.3f)
                lineToRelative(-96f, 64f)
                curveToRelative(-11f, 7.4f, -25.9f, 4.4f, -33.3f, -6.7f)
                reflectiveCurveToRelative(-4.4f, -25.9f, 6.7f, -33.3f)
                lineToRelative(96f, -64f)
                close()
            }
        }.build()
        return _LandMineOn!!
    }

@Suppress("ObjectPropertyName")
private var _LandMineOn: ImageVector? = null
