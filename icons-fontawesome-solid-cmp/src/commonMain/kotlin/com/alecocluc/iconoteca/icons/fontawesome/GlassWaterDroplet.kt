package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.GlassWaterDroplet: ImageVector
    get() {
        if (_GlassWaterDroplet != null) {
            return _GlassWaterDroplet!!
        }
        _GlassWaterDroplet = ImageVector.Builder(
            name = "GlassWaterDroplet",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 0f)
                curveTo(23.1f, 0f, 14.6f, 3.7f, 8.6f, 10.2f)
                reflectiveCurveTo(-0.6f, 25.4f, 0.1f, 34.3f)
                lineTo(28.9f, 437.7f)
                curveToRelative(3f, 41.9f, 37.8f, 74.3f, 79.8f, 74.3f)
                lineToRelative(166.6f, 0f)
                curveToRelative(42f, 0f, 76.8f, -32.4f, 79.8f, -74.3f)
                lineTo(383.9f, 34.3f)
                curveToRelative(0.6f, -8.9f, -2.4f, -17.6f, -8.5f, -24.1f)
                reflectiveCurveTo(360.9f, 0f, 352f, 0f)
                lineTo(32f, 0f)
                close()
                moveTo(83f, 297.5f)
                lineTo(66.4f, 64f)
                lineTo(317.6f, 64f)
                lineTo(301f, 297.5f)
                lineTo(288f, 304f)
                curveToRelative(-20.1f, 10.1f, -43.9f, 10.1f, -64f, 0f)
                reflectiveCurveToRelative(-43.9f, -10.1f, -64f, 0f)
                reflectiveCurveToRelative(-43.9f, 10.1f, -64f, 0f)
                lineToRelative(-13f, -6.5f)
                close()
                moveTo(256f, 196f)
                curveToRelative(0f, -24f, -33.7f, -70.1f, -52.2f, -93.5f)
                curveToRelative(-6.1f, -7.7f, -17.5f, -7.7f, -23.6f, 0f)
                curveToRelative(-18.5f, 23.4f, -52.2f, 69.5f, -52.2f, 93.5f)
                curveToRelative(0f, 33.1f, 28.7f, 60f, 64f, 60f)
                reflectiveCurveToRelative(64f, -26.9f, 64f, -60f)
                close()
            }
        }.build()
        return _GlassWaterDroplet!!
    }

@Suppress("ObjectPropertyName")
private var _GlassWaterDroplet: ImageVector? = null
