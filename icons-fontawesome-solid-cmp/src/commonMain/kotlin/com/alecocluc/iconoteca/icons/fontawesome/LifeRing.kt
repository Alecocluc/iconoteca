package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.LifeRing: ImageVector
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
                moveTo(367.2f, 412.5f)
                curveTo(335.9f, 434.9f, 297.5f, 448f, 256f, 448f)
                reflectiveCurveToRelative(-79.9f, -13.1f, -111.2f, -35.5f)
                lineToRelative(58f, -58f)
                curveToRelative(15.8f, 8.6f, 34f, 13.5f, 53.3f, 13.5f)
                reflectiveCurveToRelative(37.4f, -4.9f, 53.3f, -13.5f)
                lineToRelative(58f, 58f)
                close()
                moveToRelative(90.7f, 0.8f)
                curveToRelative(33.8f, -43.4f, 54f, -98f, 54f, -157.3f)
                reflectiveCurveTo(491.8f, 142.1f, 458f, 98.7f)
                curveToRelative(9f, -12.5f, 7.9f, -30.1f, -3.4f, -41.3f)
                reflectiveCurveTo(425.8f, 45f, 413.3f, 54f)
                curveTo(369.9f, 20.2f, 315.3f, 0f, 256f, 0f)
                reflectiveCurveTo(142.1f, 20.2f, 98.7f, 54f)
                curveToRelative(-12.5f, -9f, -30.1f, -7.9f, -41.3f, 3.4f)
                reflectiveCurveTo(45f, 86.2f, 54f, 98.7f)
                curveTo(20.2f, 142.1f, 0f, 196.7f, 0f, 256f)
                reflectiveCurveTo(20.2f, 369.9f, 54f, 413.3f)
                curveToRelative(-9f, 12.5f, -7.9f, 30.1f, 3.4f, 41.3f)
                reflectiveCurveTo(86.2f, 467f, 98.7f, 458f)
                curveToRelative(43.4f, 33.8f, 98f, 54f, 157.3f, 54f)
                reflectiveCurveToRelative(113.9f, -20.2f, 157.3f, -54f)
                curveToRelative(12.5f, 9f, 30.1f, 7.9f, 41.3f, -3.4f)
                reflectiveCurveToRelative(12.4f, -28.8f, 3.4f, -41.3f)
                close()
                moveToRelative(-45.5f, -46.1f)
                lineToRelative(-58f, -58f)
                curveToRelative(8.6f, -15.8f, 13.5f, -34f, 13.5f, -53.3f)
                reflectiveCurveToRelative(-4.9f, -37.4f, -13.5f, -53.3f)
                lineToRelative(58f, -58f)
                curveTo(434.9f, 176.1f, 448f, 214.5f, 448f, 256f)
                reflectiveCurveToRelative(-13.1f, 79.9f, -35.5f, 111.2f)
                close()
                moveTo(367.2f, 99.5f)
                lineToRelative(-58f, 58f)
                curveToRelative(-15.8f, -8.6f, -34f, -13.5f, -53.3f, -13.5f)
                reflectiveCurveToRelative(-37.4f, 4.9f, -53.3f, 13.5f)
                lineToRelative(-58f, -58f)
                curveTo(176.1f, 77.1f, 214.5f, 64f, 256f, 64f)
                reflectiveCurveToRelative(79.9f, 13.1f, 111.2f, 35.5f)
                close()
                moveTo(157.5f, 309.3f)
                lineToRelative(-58f, 58f)
                curveTo(77.1f, 335.9f, 64f, 297.5f, 64f, 256f)
                reflectiveCurveToRelative(13.1f, -79.9f, 35.5f, -111.2f)
                lineToRelative(58f, 58f)
                curveToRelative(-8.6f, 15.8f, -13.5f, 34f, -13.5f, 53.3f)
                reflectiveCurveToRelative(4.9f, 37.4f, 13.5f, 53.3f)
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
