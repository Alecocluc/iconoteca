package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Kagi: ImageVector
    get() {
        if (_Kagi != null) {
            return _Kagi!!
        }
        _Kagi = ImageVector.Builder(
            name = "Kagi",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.4829f, 18.392f)
                horizontalLineToRelative(-5.109f)
                curveToRelative(-1.3827f, 0f, -1.6231f, -1.5076f, -1.3827f, -2.1106f)
                curveToRelative(0.1203f, -0.3015f, 0.4208f, -0.7236f, 0.6612f, -1.0251f)
                curveToRelative(0.9618f, 0.5427f, 2.1039f, 0.8442f, 3.306f, 0.8442f)
                curveToRelative(3.847f, 0f, 6.9126f, -3.1357f, 6.9126f, -6.9347f)
                curveToRelative(0f, -2.0502f, -0.9016f, -3.8593f, -2.2843f, -5.186f)
                lineToRelative(0.1805f, -0.1808f)
                curveToRelative(0.3605f, -0.3618f, 0.9016f, -0.603f, 1.4426f, -0.5427f)
                lineToRelative(0.8414f, 0.0603f)
                verticalLineTo(0f)
                horizontalLineToRelative(-1.4425f)
                curveToRelative(-1.683f, 0f, -3.0656f, 1.0251f, -3.6667f, 2.4724f)
                curveToRelative(-0.6011f, -0.181f, -1.2622f, -0.3016f, -1.9234f, -0.3016f)
                curveToRelative(-3.847f, 0f, -6.9126f, 3.1357f, -6.9126f, 6.9347f)
                curveToRelative(0f, 1.5076f, 0.481f, 2.9548f, 1.3225f, 4.1005f)
                curveToRelative(-0.1203f, 0.1206f, -0.3005f, 0.2412f, -0.4208f, 0.3015f)
                lineToRelative(-0.1803f, 0.181f)
                curveToRelative(-1.3826f, 1.3266f, -2.0436f, 3.015f, -1.6832f, 4.9448f)
                curveToRelative(0.1805f, 1.025f, 1.0821f, 2.1105f, 1.9838f, 2.7134f)
                curveToRelative(0.601f, 0.4222f, 1.3824f, 0.6031f, 2.1637f, 0.6031f)
                lineToRelative(5.7706f, -0.2413f)
                curveToRelative(0.6612f, 0f, 1.2623f, 0.3015f, 1.6228f, 0.9046f)
                lineTo(16.4065f, 24f)
                lineToRelative(3.5464f, -1.206f)
                lineToRelative(-0.6011f, -1.3268f)
                curveToRelative(-0.9016f, -1.8692f, -2.765f, -3.0752f, -4.869f, -3.0752f)
                moveTo(12.0186f, 5.8493f)
                curveToRelative(1.8033f, 0f, 3.306f, 1.5075f, 3.306f, 3.3165f)
                reflectiveCurveToRelative(-1.5027f, 3.3166f, -3.306f, 3.3166f)
                reflectiveCurveToRelative(-3.306f, -1.5075f, -3.306f, -3.3166f)
                curveToRelative(0f, -1.8693f, 1.4426f, -3.3166f, 3.306f, -3.3166f)
            }
        }.build()
        return _Kagi!!
    }

@Suppress("ObjectPropertyName")
private var _Kagi: ImageVector? = null
