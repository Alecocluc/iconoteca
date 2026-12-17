package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HorseHead: ImageVector
    get() {
        if (_HorseHead != null) {
            return _HorseHead!!
        }
        _HorseHead = ImageVector.Builder(
            name = "HorseHead",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 464f)
                lineTo(0f, 316.9f)
                curveTo(0f, 208.5f, 68.3f, 111.8f, 170.5f, 75.6f)
                lineTo(340.2f, 15.5f)
                curveToRelative(21.4f, -7.6f, 43.8f, 8.3f, 43.8f, 30.9f)
                curveToRelative(0f, 11f, -5.5f, 21.2f, -14.6f, 27.3f)
                lineTo(336f, 96f)
                curveToRelative(48.1f, 0f, 91.2f, 29.8f, 108.1f, 74.9f)
                lineToRelative(48.6f, 129.5f)
                curveToRelative(11.8f, 31.4f, 4.1f, 66.8f, -19.6f, 90.5f)
                curveToRelative(-16f, 16f, -37.8f, 25.1f, -60.5f, 25.1f)
                lineToRelative(-3.4f, 0f)
                curveToRelative(-26.1f, 0f, -50.9f, -11.6f, -67.6f, -31.7f)
                lineToRelative(-32.3f, -38.7f)
                curveToRelative(-11.7f, 4.1f, -24.2f, 6.4f, -37.3f, 6.4f)
                lineToRelative(-0.1f, 0f)
                curveToRelative(-6.3f, 0f, -12.5f, -0.5f, -18.6f, -1.5f)
                curveToRelative(-3.6f, -0.6f, -7.2f, -1.4f, -10.7f, -2.3f)
                lineToRelative(0f, 0f)
                curveToRelative(-28.9f, -7.8f, -53.1f, -26.8f, -67.8f, -52.2f)
                curveToRelative(-4.4f, -7.7f, -14.2f, -10.3f, -21.9f, -5.8f)
                reflectiveCurveToRelative(-10.3f, 14.2f, -5.8f, 21.9f)
                curveToRelative(24f, 41.5f, 68.3f, 70f, 119.3f, 71.9f)
                lineToRelative(47.2f, 70.8f)
                curveToRelative(4f, 6.1f, 6.2f, 13.2f, 6.2f, 20.4f)
                curveToRelative(0f, 20.3f, -16.5f, 36.8f, -36.8f, 36.8f)
                lineTo(48f, 512f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                close()
                moveTo(328f, 224f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 48f)
                close()
            }
        }.build()
        return _HorseHead!!
    }

@Suppress("ObjectPropertyName")
private var _HorseHead: ImageVector? = null
