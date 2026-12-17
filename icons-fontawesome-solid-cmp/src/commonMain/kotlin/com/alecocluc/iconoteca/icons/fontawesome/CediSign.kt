package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CediSign: ImageVector
    get() {
        if (_CediSign != null) {
            return _CediSign!!
        }
        _CediSign = ImageVector.Builder(
            name = "CediSign",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 32f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 26.5f)
                curveTo(88.8f, 73.9f, 16f, 156.4f, 16f, 256f)
                reflectiveCurveTo(88.8f, 438.1f, 184f, 453.5f)
                lineToRelative(0f, 26.5f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -24.6f)
                curveToRelative(46.8f, -3.7f, 89.1f, -23.6f, 121.3f, -53.9f)
                curveToRelative(12.9f, -12.1f, 13.4f, -32.4f, 1.3f, -45.2f)
                reflectiveCurveToRelative(-32.4f, -13.4f, -45.2f, -1.3f)
                curveToRelative(-20.7f, 19.6f, -47.6f, 32.7f, -77.3f, 36.2f)
                lineToRelative(0f, -270.1f)
                curveToRelative(29.8f, 3.5f, 56.6f, 16.6f, 77.3f, 36.2f)
                curveToRelative(12.9f, 12.1f, 33.1f, 11.5f, 45.2f, -1.3f)
                reflectiveCurveToRelative(11.5f, -33.1f, -1.3f, -45.2f)
                curveTo(321.1f, 80.2f, 278.8f, 60.3f, 232f, 56.6f)
                lineTo(232f, 32f)
                close()
                moveToRelative(-48f, 91.8f)
                lineToRelative(0f, 264.4f)
                curveTo(124.3f, 373.8f, 80f, 320.1f, 80f, 256f)
                reflectiveCurveToRelative(44.3f, -117.8f, 104f, -132.2f)
                close()
            }
        }.build()
        return _CediSign!!
    }

@Suppress("ObjectPropertyName")
private var _CediSign: ImageVector? = null
