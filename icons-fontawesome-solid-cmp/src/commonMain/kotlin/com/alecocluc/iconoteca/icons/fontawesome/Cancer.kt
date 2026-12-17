package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Cancer: ImageVector
    get() {
        if (_Cancer != null) {
            return _Cancer!!
        }
        _Cancer = ImageVector.Builder(
            name = "Cancer",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(408f, 152f)
                curveToRelative(57.4f, 0f, 104f, 46.6f, 104f, 104f)
                curveToRelative(0f, 141.4f, -114.6f, 256f, -256f, 256f)
                curveToRelative(-54.3f, 0f, -104.8f, -17f, -146.3f, -45.9f)
                curveToRelative(-14.5f, -10.1f, -18f, -30.1f, -7.9f, -44.6f)
                reflectiveCurveToRelative(30.1f, -18f, 44.6f, -7.9f)
                curveToRelative(31.1f, 21.7f, 68.9f, 34.4f, 109.7f, 34.4f)
                curveToRelative(67.9f, 0f, 127.5f, -35.3f, 161.7f, -88.5f)
                curveToRelative(-3.2f, 0.3f, -6.4f, 0.5f, -9.7f, 0.5f)
                curveToRelative(-57.4f, 0f, -104f, -46.6f, -104f, -104f)
                reflectiveCurveToRelative(46.6f, -104f, 104f, -104f)
                close()
                moveTo(256f, 0f)
                curveToRelative(54.3f, 0f, 104.8f, 17f, 146.3f, 45.9f)
                curveToRelative(14.5f, 10.1f, 18f, 30.1f, 7.9f, 44.6f)
                reflectiveCurveToRelative(-30.1f, 18f, -44.6f, 7.9f)
                curveToRelative(-31.1f, -21.7f, -68.9f, -34.4f, -109.7f, -34.4f)
                curveToRelative(-67.9f, 0f, -127.5f, 35.2f, -161.7f, 88.4f)
                curveToRelative(3.2f, -0.3f, 6.4f, -0.4f, 9.7f, -0.4f)
                curveToRelative(57.4f, 0f, 104f, 46.6f, 104f, 104f)
                reflectiveCurveTo(161.4f, 360f, 104f, 360f)
                reflectiveCurveTo(0f, 313.4f, 0f, 256f)
                curveTo(0f, 254.1f, 0f, 252.2f, 0.1f, 250.4f)
                curveTo(3.1f, 111.6f, 116.5f, 0f, 256f, 0f)
                close()
                moveTo(104f, 216f)
                arcToRelative(40f, 40f, 0f, true, false, 0f, 80f)
                arcToRelative(40f, 40f, 0f, true, false, 0f, -80f)
                close()
                moveToRelative(304f, 0f)
                arcToRelative(40f, 40f, 0f, true, false, 0f, 80f)
                arcToRelative(40f, 40f, 0f, true, false, 0f, -80f)
                close()
            }
        }.build()
        return _Cancer!!
    }

@Suppress("ObjectPropertyName")
private var _Cancer: ImageVector? = null
