package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.Sun: ImageVector
    get() {
        if (_Sun != null) {
            return _Sun!!
        }
        _Sun = ImageVector.Builder(
            name = "Sun",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, -32f)
                curveToRelative(8f, 0f, 15.4f, 4f, 19.9f, 10.6f)
                lineToRelative(58.8f, 87.4f)
                lineToRelative(103.4f, -20.2f)
                curveToRelative(7.8f, -1.5f, 15.9f, 0.9f, 21.6f, 6.6f)
                reflectiveCurveToRelative(8.1f, 13.8f, 6.6f, 21.6f)
                lineTo(478f, 177.3f)
                lineTo(565.4f, 236.1f)
                curveTo(572f, 240.5f, 576f, 248f, 576f, 256f)
                reflectiveCurveToRelative(-4f, 15.4f, -10.6f, 19.9f)
                lineTo(478f, 334.7f)
                lineTo(498.2f, 438f)
                curveToRelative(1.5f, 7.8f, -0.9f, 15.9f, -6.6f, 21.6f)
                reflectiveCurveToRelative(-13.8f, 8.1f, -21.6f, 6.6f)
                lineTo(366.7f, 446f)
                lineTo(307.9f, 533.4f)
                curveTo(303.4f, 540f, 296f, 544f, 288f, 544f)
                reflectiveCurveToRelative(-15.4f, -4f, -19.9f, -10.6f)
                lineTo(209.3f, 446f)
                lineTo(105.9f, 466.2f)
                curveToRelative(-7.8f, 1.5f, -15.9f, -0.9f, -21.6f, -6.6f)
                reflectiveCurveToRelative(-8.1f, -13.8f, -6.6f, -21.6f)
                lineTo(98f, 334.7f)
                lineTo(10.6f, 275.9f)
                curveTo(4f, 271.4f, 0f, 264f, 0f, 256f)
                reflectiveCurveToRelative(4f, -15.4f, 10.6f, -19.9f)
                lineTo(98f, 177.3f)
                lineTo(77.8f, 73.9f)
                curveToRelative(-1.5f, -7.8f, 0.9f, -15.9f, 6.6f, -21.6f)
                reflectiveCurveToRelative(13.8f, -8.1f, 21.6f, -6.6f)
                lineToRelative(103.3f, 20.2f)
                lineToRelative(58.8f, -87.4f)
                lineToRelative(1.8f, -2.3f)
                curveTo(274.4f, -29f, 281f, -32f, 288f, -32f)
                close()
                moveToRelative(-47.8f, 138f)
                curveToRelative(-5.4f, 8f, -15f, 12f, -24.5f, 10.2f)
                lineToRelative(-84f, -16.4f)
                lineToRelative(16.4f, 84f)
                curveToRelative(1.8f, 9.5f, -2.2f, 19.1f, -10.2f, 24.5f)
                lineTo(67f, 256f)
                lineTo(138f, 303.8f)
                curveToRelative(8f, 5.4f, 12f, 15f, 10.2f, 24.5f)
                lineToRelative(-16.4f, 84f)
                lineToRelative(84f, -16.4f)
                lineToRelative(3.5f, -0.4f)
                curveToRelative(8.3f, -0.4f, 16.3f, 3.6f, 21f, 10.6f)
                lineToRelative(47.8f, 71f)
                lineToRelative(47.8f, -71f)
                lineToRelative(2.2f, -2.8f)
                curveToRelative(5.6f, -6.1f, 14f, -9f, 22.3f, -7.3f)
                lineToRelative(84f, 16.4f)
                lineToRelative(-16.4f, -84f)
                curveToRelative(-1.8f, -9.5f, 2.2f, -19.1f, 10.2f, -24.5f)
                lineToRelative(71f, -47.8f)
                lineToRelative(-71f, -47.8f)
                curveToRelative(-8f, -5.4f, -12f, -15f, -10.2f, -24.5f)
                lineToRelative(16.4f, -84f)
                lineToRelative(-84f, 16.4f)
                curveToRelative(-9.5f, 1.8f, -19.1f, -2.2f, -24.5f, -10.2f)
                lineToRelative(-47.8f, -71f)
                lineToRelative(-47.8f, 71f)
                close()
                moveTo(288f, 376f)
                arcToRelative(120f, 120f, 0f, true, true, 0f, -240f)
                arcToRelative(120f, 120f, 0f, true, true, 0f, 240f)
                close()
                moveToRelative(0f, -192f)
                arcToRelative(72f, 72f, 0f, true, false, 0f, 144f)
                arcToRelative(72f, 72f, 0f, true, false, 0f, -144f)
                close()
            }
        }.build()
        return _Sun!!
    }

@Suppress("ObjectPropertyName")
private var _Sun: ImageVector? = null
