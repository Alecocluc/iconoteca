package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PersonWalkingWithCane: ImageVector
    get() {
        if (_PersonWalkingWithCane != null) {
            return _PersonWalkingWithCane!!
        }
        _PersonWalkingWithCane = ImageVector.Builder(
            name = "PersonWalkingWithCane",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, -32f)
                arcToRelative(56f, 56f, 0f, true, true, 0f, 112f)
                arcToRelative(56f, 56f, 0f, true, true, 0f, -112f)
                close()
                moveTo(160f, 205.3f)
                lineToRelative(-22.6f, 22.6f)
                curveToRelative(-6f, 6f, -9.4f, 14.1f, -9.4f, 22.6f)
                lineToRelative(0f, 37.5f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -37.5f)
                curveToRelative(0f, -25.5f, 10.1f, -49.9f, 28.1f, -67.9f)
                lineToRelative(34.4f, -34.4f)
                curveToRelative(23.2f, -23.2f, 54.6f, -36.2f, 87.3f, -36.2f)
                curveToRelative(36.1f, 0f, 70.3f, 15.8f, 93.8f, 43.1f)
                lineToRelative(68.6f, 80f)
                curveToRelative(11.5f, 13.4f, 9.9f, 33.6f, -3.5f, 45.1f)
                reflectiveCurveToRelative(-33.6f, 9.9f, -45.1f, -3.5f)
                lineToRelative(-55.7f, -65f)
                lineToRelative(0f, 118.6f)
                lineToRelative(34.5f, 29.6f)
                curveToRelative(17.7f, 15.2f, 29.3f, 36.2f, 32.6f, 59.3f)
                lineToRelative(12.6f, 88.1f)
                curveToRelative(2.5f, 17.5f, -9.7f, 33.7f, -27.2f, 36.2f)
                reflectiveCurveToRelative(-33.7f, -9.7f, -36.2f, -27.2f)
                lineToRelative(-12.6f, -88.1f)
                curveToRelative(-1.1f, -7.7f, -5f, -14.7f, -10.9f, -19.8f)
                lineToRelative(-71.4f, -61.2f)
                curveToRelative(-21.3f, -18.2f, -33.5f, -44.9f, -33.5f, -72.9f)
                lineToRelative(0f, -69.3f)
                close()
                moveToRelative(0.1f, 165.8f)
                curveToRelative(2.4f, 2.3f, 4.8f, 4.6f, 7.4f, 6.8f)
                lineToRelative(46f, 39.4f)
                lineToRelative(-2.2f, 7.6f)
                curveToRelative(-4.5f, 15.7f, -12.9f, 30f, -24.4f, 41.5f)
                lineToRelative(-68.3f, 68.3f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(68.3f, -68.3f)
                curveToRelative(3.8f, -3.8f, 6.6f, -8.6f, 8.1f, -13.8f)
                lineTo(160.1f, 371f)
                close()
                moveToRelative(233.5f, -62.2f)
                curveToRelative(10.6f, -8f, 25.6f, -5.8f, 33.6f, 4.8f)
                lineToRelative(144f, 192f)
                curveToRelative(8f, 10.6f, 5.8f, 25.6f, -4.8f, 33.6f)
                reflectiveCurveToRelative(-25.6f, 5.8f, -33.6f, -4.8f)
                lineToRelative(-144f, -192f)
                curveToRelative(-8f, -10.6f, -5.8f, -25.6f, 4.8f, -33.6f)
                close()
            }
        }.build()
        return _PersonWalkingWithCane!!
    }

@Suppress("ObjectPropertyName")
private var _PersonWalkingWithCane: ImageVector? = null
