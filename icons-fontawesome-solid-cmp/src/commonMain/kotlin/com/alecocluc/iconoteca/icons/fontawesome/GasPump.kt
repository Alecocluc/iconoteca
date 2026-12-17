package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.GasPump: ImageVector
    get() {
        if (_GasPump != null) {
            return _GasPump!!
        }
        _GasPump = ImageVector.Builder(
            name = "GasPump",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 64f)
                curveTo(32f, 28.7f, 60.7f, 0f, 96f, 0f)
                lineTo(256f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 192f)
                lineToRelative(8f, 0f)
                curveToRelative(48.6f, 0f, 88f, 39.4f, 88f, 88f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -154f)
                curveToRelative(-27.6f, -7.1f, -48f, -32.2f, -48f, -62f)
                lineToRelative(0f, -59.5f)
                lineToRelative(-25.8f, -28.3f)
                curveToRelative(-8.9f, -9.8f, -8.2f, -25f, 1.6f, -33.9f)
                reflectiveCurveToRelative(25f, -8.2f, 33.9f, 1.6f)
                lineToRelative(71.7f, 78.8f)
                curveToRelative(9.4f, 10.3f, 14.6f, 23.7f, 14.6f, 37.7f)
                lineTo(512f, 376f)
                curveToRelative(0f, 39.8f, -32.2f, 72f, -72f, 72f)
                reflectiveCurveToRelative(-72f, -32.2f, -72f, -72f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -22.1f, -17.9f, -40f, -40f, -40f)
                lineToRelative(-8f, 0f)
                lineToRelative(0f, 161.4f)
                curveToRelative(9.3f, 3.3f, 16f, 12.2f, 16f, 22.6f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                lineTo(40f, 512f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                curveToRelative(0f, -10.5f, 6.7f, -19.3f, 16f, -22.6f)
                lineTo(32f, 64f)
                close()
                moveTo(96f, 80f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(128f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineTo(112f, 64f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                close()
            }
        }.build()
        return _GasPump!!
    }

@Suppress("ObjectPropertyName")
private var _GasPump: ImageVector? = null
