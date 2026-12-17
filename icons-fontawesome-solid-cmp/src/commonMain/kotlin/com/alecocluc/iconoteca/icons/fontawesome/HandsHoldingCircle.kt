package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HandsHoldingCircle: ImageVector
    get() {
        if (_HandsHoldingCircle != null) {
            return _HandsHoldingCircle!!
        }
        _HandsHoldingCircle = ImageVector.Builder(
            name = "HandsHoldingCircle",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 0f)
                arcToRelative(128f, 128f, 0f, true, true, 0f, 256f)
                arcToRelative(128f, 128f, 0f, true, true, 0f, -256f)
                close()
                moveTo(40f, 64f)
                curveToRelative(22.1f, 0f, 40f, 17.9f, 40f, 40f)
                lineToRelative(0f, 160.2f)
                curveToRelative(0f, 17f, 6.7f, 33.3f, 18.7f, 45.3f)
                lineToRelative(51.1f, 51.1f)
                curveToRelative(8.3f, 8.3f, 21.3f, 9.6f, 31f, 3.1f)
                curveToRelative(12.9f, -8.6f, 14.7f, -26.9f, 3.7f, -37.8f)
                curveToRelative(-7.3f, -7.3f, -23.1f, -23.1f, -47.2f, -47.2f)
                curveToRelative(-12.5f, -12.5f, -12.5f, -32.8f, 0f, -45.3f)
                reflectiveCurveToRelative(32.8f, -12.5f, 45.3f, 0f)
                curveToRelative(24.1f, 24.1f, 39.9f, 39.9f, 47.2f, 47.2f)
                lineToRelative(0f, 0f)
                lineToRelative(25.3f, 25.3f)
                curveToRelative(21f, 21f, 32.8f, 49.5f, 32.8f, 79.2f)
                lineToRelative(0f, 78.9f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-66.7f, 0f)
                curveToRelative(-17f, 0f, -33.3f, -6.7f, -45.3f, -18.7f)
                lineTo(28.1f, 393.4f)
                curveTo(10.1f, 375.4f, 0f, 351f, 0f, 325.5f)
                lineTo(0f, 104f)
                curveTo(0f, 81.9f, 17.9f, 64f, 40f, 64f)
                close()
                moveToRelative(560f, 0f)
                curveToRelative(22.1f, 0f, 40f, 17.9f, 40f, 40f)
                lineToRelative(0f, 221.5f)
                curveToRelative(0f, 25.5f, -10.1f, 49.9f, -28.1f, 67.9f)
                lineTo(512f, 493.3f)
                curveToRelative(-12f, 12f, -28.3f, 18.7f, -45.3f, 18.7f)
                lineTo(400f, 512f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -78.9f)
                curveToRelative(0f, -29.7f, 11.8f, -58.2f, 32.8f, -79.2f)
                lineToRelative(25.3f, -25.3f)
                lineToRelative(0f, 0f)
                curveToRelative(7.3f, -7.3f, 23.1f, -23.1f, 47.2f, -47.2f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                reflectiveCurveToRelative(12.5f, 32.8f, 0f, 45.3f)
                curveToRelative(-24.1f, 24.1f, -39.9f, 39.9f, -47.2f, 47.2f)
                curveToRelative(-11f, 11f, -9.2f, 29.2f, 3.7f, 37.8f)
                curveToRelative(9.7f, 6.5f, 22.7f, 5.2f, 31f, -3.1f)
                lineToRelative(51.1f, -51.1f)
                curveToRelative(12f, -12f, 18.7f, -28.3f, 18.7f, -45.3f)
                lineTo(560f, 104f)
                curveToRelative(0f, -22.1f, 17.9f, -40f, 40f, -40f)
                close()
            }
        }.build()
        return _HandsHoldingCircle!!
    }

@Suppress("ObjectPropertyName")
private var _HandsHoldingCircle: ImageVector? = null
