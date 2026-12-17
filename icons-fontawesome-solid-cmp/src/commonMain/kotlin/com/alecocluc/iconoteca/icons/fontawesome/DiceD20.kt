package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.DiceD20: ImageVector
    get() {
        if (_DiceD20 != null) {
            return _DiceD20!!
        }
        _DiceD20 = ImageVector.Builder(
            name = "DiceD20",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224.4f, -8.2f)
                curveToRelative(19.6f, -11.1f, 43.6f, -11.1f, 63.1f, 0f)
                lineToRelative(192f, 108.8f)
                curveToRelative(20f, 11.4f, 32.4f, 32.6f, 32.4f, 55.7f)
                lineToRelative(0f, 215.6f)
                curveToRelative(0f, 23f, -12.4f, 44.3f, -32.4f, 55.7f)
                lineToRelative(-192f, 108.8f)
                curveToRelative(-19.6f, 11.1f, -43.6f, 11.1f, -63.1f, 0f)
                lineTo(32.4f, 427.5f)
                curveTo(12.4f, 416.1f, 0f, 394.8f, 0f, 371.8f)
                lineTo(0f, 156.2f)
                curveToRelative(0f, -23f, 12.4f, -44.3f, 32.4f, -55.7f)
                lineTo(224.4f, -8.2f)
                close()
                moveToRelative(52f, 73.2f)
                curveTo(267f, 49.8f, 245f, 49.8f, 235.6f, 65f)
                lineToRelative(-76.6f, 123.7f)
                lineToRelative(-85.4f, -46.3f)
                lineToRelative(-3.8f, -1.6f)
                curveToRelative(-8.9f, -2.7f, -18.8f, 1.1f, -23.4f, 9.6f)
                reflectiveCurveToRelative(-2.4f, 18.9f, 4.7f, 24.8f)
                lineToRelative(3.3f, 2.3f)
                lineToRelative(83.4f, 45.2f)
                lineToRelative(-74.6f, 120.6f)
                curveTo(55.3f, 356.2f, 61f, 373f, 75f, 378.4f)
                lineToRelative(161f, 61.9f)
                lineToRelative(0f, 39.7f)
                curveToRelative(0f, 11f, 9f, 20f, 20f, 20f)
                reflectiveCurveToRelative(20f, -9f, 20f, -20f)
                lineToRelative(0f, -39.7f)
                lineToRelative(161f, -61.9f)
                curveToRelative(14f, -5.4f, 19.7f, -22.2f, 11.8f, -35f)
                lineToRelative(-74.7f, -120.6f)
                lineToRelative(83.4f, -45.2f)
                curveToRelative(9.7f, -5.3f, 13.3f, -17.4f, 8.1f, -27.1f)
                reflectiveCurveToRelative(-17.4f, -13.3f, -27.1f, -8.1f)
                lineTo(353f, 188.7f)
                lineTo(276.4f, 65f)
                close()
                moveToRelative(-47f, 329.9f)
                lineToRelative(-122f, -46.9f)
                lineToRelative(54.5f, -88.1f)
                lineToRelative(67.5f, 135f)
                close()
                moveTo(404.6f, 348f)
                lineToRelative(-122f, 46.9f)
                lineToRelative(67.5f, -135f)
                lineToRelative(54.5f, 88.1f)
                close()
                moveTo(319.3f, 232f)
                lineTo(256f, 358.6f)
                lineTo(192.7f, 232f)
                lineTo(319.3f, 232f)
                close()
                moveTo(308f, 192f)
                lineToRelative(-104.1f, 0f)
                lineToRelative(52f, -84f)
                lineToRelative(52f, 84f)
                close()
            }
        }.build()
        return _DiceD20!!
    }

@Suppress("ObjectPropertyName")
private var _DiceD20: ImageVector? = null
