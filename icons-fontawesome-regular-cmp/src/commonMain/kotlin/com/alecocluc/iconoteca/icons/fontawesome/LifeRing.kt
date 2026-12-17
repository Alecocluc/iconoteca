package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.LifeRing: ImageVector
    get() {
        if (_LifeRing != null) {
            return _LifeRing!!
        }
        _LifeRing = ImageVector.Builder(
            name = "LifeRing",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(385.1f, 419.1f)
                curveTo(349.7f, 447.2f, 304.8f, 464f, 256f, 464f)
                reflectiveCurveToRelative(-93.7f, -16.8f, -129.1f, -44.9f)
                lineToRelative(80.4f, -80.4f)
                curveToRelative(14.3f, 8.4f, 31f, 13.3f, 48.8f, 13.3f)
                reflectiveCurveToRelative(34.5f, -4.8f, 48.8f, -13.3f)
                lineToRelative(80.4f, 80.4f)
                close()
                moveToRelative(68.1f, 0.2f)
                curveTo(489.9f, 374.9f, 512f, 318.1f, 512f, 256f)
                reflectiveCurveTo(489.9f, 137.1f, 453.2f, 92.7f)
                lineTo(465f, 81f)
                curveToRelative(9.4f, -9.4f, 9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(-24.6f, -9.4f, -33.9f, 0f)
                lineTo(419.3f, 58.8f)
                curveTo(374.9f, 22.1f, 318.1f, 0f, 256f, 0f)
                reflectiveCurveTo(137.1f, 22.1f, 92.7f, 58.8f)
                lineTo(81f, 47f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                reflectiveCurveTo(37.7f, 71.6f, 47f, 81f)
                lineTo(58.8f, 92.7f)
                curveTo(22.1f, 137.1f, 0f, 193.9f, 0f, 256f)
                reflectiveCurveTo(22.1f, 374.9f, 58.8f, 419.3f)
                lineTo(47f, 431f)
                curveToRelative(-9.4f, 9.4f, -9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(24.6f, 9.4f, 33.9f, 0f)
                lineToRelative(11.8f, -11.8f)
                curveTo(137.1f, 489.9f, 193.9f, 512f, 256f, 512f)
                reflectiveCurveToRelative(118.9f, -22.1f, 163.3f, -58.8f)
                lineTo(431f, 465f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-11.8f, -11.8f)
                close()
                moveToRelative(-34.1f, -34.1f)
                lineToRelative(-80.4f, -80.4f)
                curveToRelative(8.4f, -14.3f, 13.3f, -31f, 13.3f, -48.8f)
                reflectiveCurveToRelative(-4.8f, -34.5f, -13.3f, -48.8f)
                lineToRelative(80.4f, -80.4f)
                curveTo(447.2f, 162.3f, 464f, 207.2f, 464f, 256f)
                reflectiveCurveToRelative(-16.8f, 93.7f, -44.9f, 129.1f)
                close()
                moveTo(385.1f, 92.9f)
                lineToRelative(-80.4f, 80.4f)
                curveToRelative(-14.3f, -8.4f, -31f, -13.3f, -48.8f, -13.3f)
                reflectiveCurveToRelative(-34.5f, 4.8f, -48.8f, 13.3f)
                lineTo(126.9f, 92.9f)
                curveTo(162.3f, 64.8f, 207.2f, 48f, 256f, 48f)
                reflectiveCurveToRelative(93.7f, 16.8f, 129.1f, 44.9f)
                close()
                moveTo(173.3f, 304.8f)
                lineTo(92.9f, 385.1f)
                curveTo(64.8f, 349.7f, 48f, 304.8f, 48f, 256f)
                reflectiveCurveToRelative(16.8f, -93.7f, 44.9f, -129.1f)
                lineToRelative(80.4f, 80.4f)
                curveToRelative(-8.4f, 14.3f, -13.3f, 31f, -13.3f, 48.8f)
                reflectiveCurveToRelative(4.8f, 34.5f, 13.3f, 48.8f)
                close()
                moveTo(208f, 256f)
                arcToRelative(48f, 48f, 0f, true, true, 96f, 0f)
                arcToRelative(48f, 48f, 0f, true, true, -96f, 0f)
                close()
            }
        }.build()
        return _LifeRing!!
    }

@Suppress("ObjectPropertyName")
private var _LifeRing: ImageVector? = null
