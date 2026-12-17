package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HouseLock: ImageVector
    get() {
        if (_HouseLock != null) {
            return _HouseLock!!
        }
        _HouseLock = ImageVector.Builder(
            name = "HouseLock",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(528f, 224.1f)
                curveToRelative(44.2f, 0f, 80f, 35.8f, 80f, 80f)
                lineToRelative(0f, 50.6f)
                curveToRelative(18.6f, 6.6f, 32f, 24.4f, 32f, 45.3f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-128f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -20.9f, 13.4f, -38.7f, 32f, -45.3f)
                lineToRelative(0f, -50.6f)
                curveToRelative(0f, -44.2f, 35.8f, -80f, 80f, -80f)
                close()
                moveTo(268.6f, 6.5f)
                curveToRelative(12.2f, -9.3f, 29.7f, -8.7f, 41.2f, 2f)
                lineToRelative(185f, 171.8f)
                curveTo(440.2f, 195f, 400f, 244.8f, 400f, 304f)
                lineToRelative(0f, 24.4f)
                curveToRelative(-19.6f, 17.6f, -32f, 43.1f, -32f, 71.5f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 5.5f, 0.5f, 10.9f, 1.3f, 16.1f)
                lineTo(144f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -176f)
                lineToRelative(-16f, 0f)
                curveToRelative(-13.2f, 0f, -25f, -8.1f, -29.8f, -20.3f)
                reflectiveCurveToRelative(-1.6f, -26.2f, 8f, -35.1f)
                lineToRelative(224f, -208f)
                lineToRelative(2.4f, -2f)
                close()
                moveTo(272f, 320f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 96f)
                lineToRelative(96f, 0f)
                lineToRelative(0f, -87.3f)
                curveToRelative(0f, -16.5f, 7f, -31.5f, 18.4f, -42.1f)
                curveToRelative(-8.7f, -9f, -20.9f, -14.6f, -34.4f, -14.6f)
                lineToRelative(-32f, 0f)
                close()
                moveToRelative(256f, -47.9f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 47.9f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -47.9f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                close()
            }
        }.build()
        return _HouseLock!!
    }

@Suppress("ObjectPropertyName")
private var _HouseLock: ImageVector? = null
