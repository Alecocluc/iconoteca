package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FlagCheckered: ImageVector
    get() {
        if (_FlagCheckered != null) {
            return _FlagCheckered!!
        }
        _FlagCheckered = ImageVector.Builder(
            name = "FlagCheckered",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 0f)
                curveTo(49.7f, 0f, 64f, 14.3f, 64f, 32f)
                lineToRelative(0f, 16f)
                lineToRelative(69f, -17.2f)
                curveToRelative(38.1f, -9.5f, 78.3f, -5.1f, 113.5f, 12.5f)
                curveToRelative(46.3f, 23.2f, 100.8f, 23.2f, 147.1f, 0f)
                lineToRelative(9.6f, -4.8f)
                curveTo(423.8f, 28.1f, 448f, 43.1f, 448f, 66.1f)
                lineToRelative(0f, 279.7f)
                curveToRelative(0f, 13.3f, -8.3f, 25.3f, -20.8f, 30f)
                lineToRelative(-34.7f, 13f)
                curveToRelative(-46.2f, 17.3f, -97.6f, 14.6f, -141.7f, -7.4f)
                curveToRelative(-37.9f, -19f, -81.4f, -23.7f, -122.5f, -13.4f)
                lineTo(64f, 384f)
                lineTo(64f, 480f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveTo(0f, 497.7f, 0f, 480f)
                lineTo(0f, 32f)
                curveTo(0f, 14.3f, 14.3f, 0f, 32f, 0f)
                close()
                moveTo(64f, 187.1f)
                lineToRelative(64f, -13.9f)
                lineToRelative(0f, 65.5f)
                lineToRelative(-64f, 13.9f)
                lineToRelative(0f, 65.5f)
                lineToRelative(48.8f, -12.2f)
                curveToRelative(5.1f, -1.3f, 10.1f, -2.4f, 15.2f, -3.3f)
                lineToRelative(0f, -63.9f)
                lineToRelative(38.9f, -8.4f)
                curveToRelative(8.3f, -1.8f, 16.7f, -2.5f, 25.1f, -2.1f)
                lineToRelative(0f, -64f)
                curveToRelative(13.6f, 0.4f, 27.2f, 2.6f, 40.4f, 6.4f)
                lineToRelative(23.6f, 6.9f)
                lineToRelative(0f, 66.7f)
                lineToRelative(-41.7f, -12.3f)
                curveToRelative(-7.3f, -2.1f, -14.8f, -3.4f, -22.3f, -3.8f)
                lineToRelative(0f, 71.4f)
                curveToRelative(21.8f, 1.9f, 43.3f, 6.7f, 64f, 14.4f)
                lineToRelative(0f, -69.8f)
                lineToRelative(22.7f, 6.7f)
                curveToRelative(13.5f, 4f, 27.3f, 6.4f, 41.3f, 7.4f)
                lineToRelative(0f, -64.2f)
                curveToRelative(-7.8f, -0.8f, -15.6f, -2.3f, -23.2f, -4.5f)
                lineToRelative(-40.8f, -12f)
                lineToRelative(0f, -62f)
                curveToRelative(-13f, -3.8f, -25.8f, -8.8f, -38.2f, -15f)
                curveToRelative(-8.2f, -4.1f, -16.9f, -7f, -25.8f, -8.8f)
                lineToRelative(0f, 72.4f)
                curveToRelative(-13f, -0.4f, -26f, 0.8f, -38.7f, 3.6f)
                lineToRelative(-25.3f, 5.5f)
                lineToRelative(0f, -75.2f)
                lineToRelative(-64f, 16f)
                lineToRelative(0f, 73.1f)
                close()
                moveTo(320f, 335.7f)
                curveToRelative(16.8f, 1.5f, 33.9f, -0.7f, 50f, -6.8f)
                lineToRelative(14f, -5.2f)
                lineToRelative(0f, -71.7f)
                lineToRelative(-7.9f, 1.8f)
                curveToRelative(-18.4f, 4.3f, -37.3f, 5.7f, -56.1f, 4.5f)
                lineToRelative(0f, 77.4f)
                close()
                moveToRelative(64f, -149.4f)
                lineToRelative(0f, -70.8f)
                curveToRelative(-20.9f, 6.1f, -42.4f, 9.1f, -64f, 9.1f)
                lineToRelative(0f, 69.4f)
                curveToRelative(13.9f, 1.4f, 28f, 0.5f, 41.7f, -2.6f)
                lineToRelative(22.3f, -5.2f)
                close()
            }
        }.build()
        return _FlagCheckered!!
    }

@Suppress("ObjectPropertyName")
private var _FlagCheckered: ImageVector? = null
