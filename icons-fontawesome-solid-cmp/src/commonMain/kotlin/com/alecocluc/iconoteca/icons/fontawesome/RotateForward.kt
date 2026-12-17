package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.RotateForward: ImageVector
    get() {
        if (_RotateForward != null) {
            return _RotateForward!!
        }
        _RotateForward = ImageVector.Builder(
            name = "RotateForward",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(488f, 192f)
                lineToRelative(-144f, 0f)
                curveToRelative(-9.7f, 0f, -18.5f, -5.8f, -22.2f, -14.8f)
                reflectiveCurveToRelative(-1.7f, -19.3f, 5.2f, -26.2f)
                lineToRelative(46.7f, -46.7f)
                curveToRelative(-75.3f, -58.6f, -184.3f, -53.3f, -253.5f, 15.9f)
                curveToRelative(-75f, 75f, -75f, 196.5f, 0f, 271.5f)
                reflectiveCurveToRelative(196.5f, 75f, 271.5f, 0f)
                curveToRelative(8.2f, -8.2f, 15.5f, -16.9f, 21.9f, -26.1f)
                curveToRelative(10.1f, -14.5f, 30.1f, -18f, 44.6f, -7.9f)
                reflectiveCurveToRelative(18f, 30.1f, 7.9f, 44.6f)
                curveToRelative(-8.5f, 12.2f, -18.2f, 23.8f, -29.1f, 34.7f)
                curveToRelative(-100f, 100f, -262.1f, 100f, -362f, 0f)
                reflectiveCurveTo(-25f, 175f, 75f, 75f)
                curveToRelative(94.3f, -94.3f, 243.7f, -99.6f, 344.3f, -16.2f)
                lineTo(471f, 7f)
                curveToRelative(6.9f, -6.9f, 17.2f, -8.9f, 26.2f, -5.2f)
                reflectiveCurveTo(512f, 14.3f, 512f, 24f)
                lineToRelative(0f, 144f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                close()
            }
        }.build()
        return _RotateForward!!
    }

@Suppress("ObjectPropertyName")
private var _RotateForward: ImageVector? = null
