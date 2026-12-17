package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.LariSign: ImageVector
    get() {
        if (_LariSign != null) {
            return _LariSign!!
        }
        _LariSign = ImageVector.Builder(
            name = "LariSign",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 41.5f)
                curveToRelative(7.9f, -1f, 15.9f, -1.5f, 24f, -1.5f)
                reflectiveCurveToRelative(16.1f, 0.5f, 24f, 1.5f)
                lineTo(216f, 24f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 54f)
                curveToRelative(58.9f, 23.8f, 103.2f, 76f, 116.2f, 139.7f)
                curveToRelative(3.5f, 17.3f, -7.7f, 34.2f, -25f, 37.7f)
                reflectiveCurveToRelative(-34.2f, -7.7f, -37.7f, -25f)
                curveToRelative(-6.7f, -33.2f, -26.4f, -61.8f, -53.4f, -80.2f)
                lineToRelative(0f, 81.8f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -101.8f)
                curveToRelative(-7.8f, -1.5f, -15.8f, -2.2f, -24f, -2.2f)
                reflectiveCurveToRelative(-16.2f, 0.8f, -24f, 2.2f)
                lineTo(168f, 232f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -81.8f)
                curveToRelative(-33.8f, 23f, -56f, 61.9f, -56f, 105.8f)
                curveToRelative(0f, 70.7f, 57.3f, 128f, 128f, 128f)
                lineToRelative(160f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(32f, 448f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(16.9f, 0f)
                curveTo(18.5f, 350f, 0f, 305.2f, 0f, 256f)
                curveTo(0f, 175.4f, 49.6f, 106.4f, 120f, 78f)
                lineToRelative(0f, -54f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                close()
            }
        }.build()
        return _LariSign!!
    }

@Suppress("ObjectPropertyName")
private var _LariSign: ImageVector? = null
