package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SolarPanel: ImageVector
    get() {
        if (_SolarPanel != null) {
            return _SolarPanel!!
        }
        _SolarPanel = ImageVector.Builder(
            name = "SolarPanel",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(121.8f, 32f)
                curveToRelative(-30f, 0f, -56f, 20.8f, -62.5f, 50.1f)
                lineTo(9.6f, 306.1f)
                curveTo(0.7f, 346.1f, 31.1f, 384f, 72f, 384f)
                lineToRelative(184.1f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(-64f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(192f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(184.1f, 0f)
                curveToRelative(40.9f, 0f, 71.4f, -37.9f, 62.5f, -77.9f)
                lineToRelative(-49.8f, -224f)
                curveTo(510.4f, 52.8f, 484.5f, 32f, 454.5f, 32f)
                lineTo(121.8f, 32f)
                close()
                moveTo(245.6f, 96f)
                lineToRelative(85.2f, 0f)
                lineToRelative(7.3f, 88f)
                lineToRelative(-99.8f, 0f)
                lineToRelative(7.3f, -88f)
                close()
                moveToRelative(-55.5f, 88f)
                lineToRelative(-87.8f, 0f)
                lineToRelative(19.6f, -88f)
                lineToRelative(75.6f, 0f)
                lineToRelative(-7.3f, 88f)
                close()
                moveTo(91.6f, 232f)
                lineToRelative(94.5f, 0f)
                lineToRelative(-7.3f, 88f)
                lineToRelative(-106.7f, 0f)
                lineToRelative(19.6f, -88f)
                close()
                moveToRelative(142.6f, 0f)
                lineToRelative(107.8f, 0f)
                lineToRelative(7.3f, 88f)
                lineToRelative(-122.5f, 0f)
                lineToRelative(7.3f, -88f)
                close()
                moveToRelative(156f, 0f)
                lineToRelative(94.5f, 0f)
                lineToRelative(19.6f, 88f)
                lineToRelative(-106.7f, 0f)
                lineToRelative(-7.3f, -88f)
                close()
                moveTo(474f, 184f)
                lineToRelative(-87.8f, 0f)
                lineToRelative(-7.3f, -88f)
                lineToRelative(75.6f, 0f)
                lineToRelative(19.6f, 88f)
                close()
            }
        }.build()
        return _SolarPanel!!
    }

@Suppress("ObjectPropertyName")
private var _SolarPanel: ImageVector? = null
