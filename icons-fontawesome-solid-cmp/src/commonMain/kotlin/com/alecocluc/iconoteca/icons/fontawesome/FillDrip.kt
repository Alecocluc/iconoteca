package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FillDrip: ImageVector
    get() {
        if (_FillDrip != null) {
            return _FillDrip!!
        }
        _FillDrip = ImageVector.Builder(
            name = "FillDrip",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(309.7f, 71.6f)
                lineToRelative(-64.4f, 64.4f)
                lineToRelative(33.4f, 33.4f)
                curveToRelative(12.5f, 12.5f, 12.5f, 32.8f, 0f, 45.3f)
                reflectiveCurveToRelative(-32.8f, 12.5f, -45.3f, 0f)
                lineToRelative(-33.4f, -33.4f)
                lineToRelative(-96.4f, 96.4f)
                curveToRelative(-2.9f, 2.9f, -5.1f, 6.5f, -6.3f, 10.3f)
                lineToRelative(321.5f, 0f)
                lineToRelative(53.7f, -53.7f)
                curveToRelative(4.9f, -4.9f, 7.6f, -11.5f, 7.6f, -18.3f)
                reflectiveCurveToRelative(-2.7f, -13.5f, -7.6f, -18.3f)
                lineTo(346.3f, 71.6f)
                curveTo(341.5f, 66.7f, 334.9f, 64f, 328f, 64f)
                reflectiveCurveToRelative(-13.5f, 2.7f, -18.3f, 7.6f)
                close()
                moveTo(58.3f, 232.4f)
                lineToRelative(96.4f, -96.4f)
                lineToRelative(-49.4f, -49.4f)
                curveToRelative(-12.5f, -12.5f, -12.5f, -32.8f, 0f, -45.3f)
                reflectiveCurveToRelative(32.8f, -12.5f, 45.3f, 0f)
                lineTo(200f, 90.7f)
                lineTo(264.4f, 26.3f)
                curveTo(281.3f, 9.5f, 304.1f, 0f, 328f, 0f)
                reflectiveCurveToRelative(46.7f, 9.5f, 63.6f, 26.3f)
                lineTo(517.7f, 152.4f)
                curveTo(534.5f, 169.3f, 544f, 192.1f, 544f, 216f)
                reflectiveCurveToRelative(-9.5f, 46.7f, -26.3f, 63.6f)
                lineTo(311.6f, 485.7f)
                curveTo(294.7f, 502.5f, 271.9f, 512f, 248f, 512f)
                reflectiveCurveToRelative(-46.7f, -9.5f, -63.6f, -26.3f)
                lineTo(58.3f, 359.6f)
                curveTo(41.5f, 342.7f, 32f, 319.9f, 32f, 296f)
                reflectiveCurveToRelative(9.5f, -46.7f, 26.3f, -63.6f)
                close()
                moveTo(512f, 544f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                curveToRelative(0f, -25.2f, 32.6f, -79.6f, 51.2f, -108.7f)
                curveToRelative(6f, -9.4f, 19.5f, -9.4f, 25.5f, 0f)
                curveToRelative(18.7f, 29.1f, 51.2f, 83.5f, 51.2f, 108.7f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                close()
            }
        }.build()
        return _FillDrip!!
    }

@Suppress("ObjectPropertyName")
private var _FillDrip: ImageVector? = null
