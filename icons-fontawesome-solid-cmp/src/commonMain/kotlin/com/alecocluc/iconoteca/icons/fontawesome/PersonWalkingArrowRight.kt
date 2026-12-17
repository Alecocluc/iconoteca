package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PersonWalkingArrowRight: ImageVector
    get() {
        if (_PersonWalkingArrowRight != null) {
            return _PersonWalkingArrowRight!!
        }
        _PersonWalkingArrowRight = ImageVector.Builder(
            name = "PersonWalkingArrowRight",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(104.5f, 24f)
                arcToRelative(56f, 56f, 0f, true, true, 112f, 0f)
                arcToRelative(56f, 56f, 0f, true, true, -112f, 0f)
                close()
                moveToRelative(-8f, 181.3f)
                lineTo(73.9f, 227.9f)
                curveToRelative(-6f, 6f, -9.4f, 14.1f, -9.4f, 22.6f)
                lineToRelative(0f, 37.5f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -37.5f)
                curveToRelative(0f, -25.5f, 10.1f, -49.9f, 28.1f, -67.9f)
                lineToRelative(35.1f, -35.1f)
                curveToRelative(22.8f, -22.8f, 53.6f, -35.6f, 85.8f, -35.6f)
                curveToRelative(36.9f, 0f, 71.8f, 16.8f, 94.8f, 45.6f)
                lineTo(262.3f, 180f)
                curveToRelative(6.1f, 7.6f, 15.3f, 12f, 25f, 12f)
                lineToRelative(33.2f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-33.2f, 0f)
                curveToRelative(-29.2f, 0f, -56.7f, -13.3f, -75f, -36f)
                lineToRelative(-3.8f, -4.7f)
                lineToRelative(0f, 115.2f)
                lineToRelative(34.5f, 29.6f)
                curveToRelative(17.7f, 15.2f, 29.3f, 36.2f, 32.6f, 59.3f)
                lineToRelative(12.6f, 88.1f)
                curveToRelative(2.5f, 17.5f, -9.7f, 33.7f, -27.2f, 36.2f)
                reflectiveCurveToRelative(-33.7f, -9.7f, -36.2f, -27.2f)
                lineToRelative(-12.6f, -88.1f)
                curveToRelative(-1.1f, -7.7f, -5f, -14.7f, -10.9f, -19.8f)
                lineTo(130f, 347.5f)
                curveToRelative(-21.3f, -18.2f, -33.5f, -44.9f, -33.5f, -72.9f)
                lineToRelative(0f, -69.3f)
                close()
                moveTo(96.6f, 371f)
                curveToRelative(2.4f, 2.3f, 4.8f, 4.6f, 7.4f, 6.8f)
                lineToRelative(46f, 39.4f)
                lineToRelative(-2.2f, 7.6f)
                curveToRelative(-4.5f, 15.7f, -12.9f, 30f, -24.4f, 41.5f)
                lineTo(55.1f, 534.6f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(68.3f, -68.3f)
                curveToRelative(3.8f, -3.8f, 6.6f, -8.6f, 8.1f, -13.8f)
                lineTo(96.6f, 371f)
                close()
                moveTo(505.5f, 345f)
                curveToRelative(-9.4f, 9.4f, -24.6f, 9.4f, -33.9f, 0f)
                reflectiveCurveToRelative(-9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(31f, -31f)
                lineToRelative(-102.1f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                lineToRelative(102.1f, 0f)
                lineToRelative(-31f, -31f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(24.6f, -9.4f, 33.9f, 0f)
                lineToRelative(72f, 72f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(-72f, 72f)
                close()
            }
        }.build()
        return _PersonWalkingArrowRight!!
    }

@Suppress("ObjectPropertyName")
private var _PersonWalkingArrowRight: ImageVector? = null
