package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.AnchorLock: ImageVector
    get() {
        if (_AnchorLock != null) {
            return _AnchorLock!!
        }
        _AnchorLock = ImageVector.Builder(
            name = "AnchorLock",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320.5f, 96f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                close()
                moveToRelative(-32f, -96f)
                curveToRelative(-53f, 0f, -96f, 43f, -96f, 96f)
                curveToRelative(0f, 41.8f, 26.7f, 77.4f, 64f, 90.5f)
                lineToRelative(0f, 257.9f)
                curveToRelative(-62.9f, -14.3f, -110.2f, -69.7f, -111.9f, -136.5f)
                lineToRelative(16.1f, 14.1f)
                curveToRelative(10f, 8.7f, 25.1f, 7.7f, 33.9f, -2.3f)
                reflectiveCurveToRelative(7.7f, -25.1f, -2.3f, -33.9f)
                lineToRelative(-64f, -56f)
                curveToRelative(-9f, -7.9f, -22.6f, -7.9f, -31.6f, 0f)
                lineToRelative(-64f, 56f)
                curveToRelative(-10f, 8.7f, -11f, 23.9f, -2.3f, 33.9f)
                reflectiveCurveToRelative(23.9f, 11f, 33.9f, 2.3f)
                lineToRelative(16.2f, -14.2f)
                curveToRelative(2.1f, 113.1f, 94.4f, 204.1f, 208f, 204.1f)
                curveToRelative(28.3f, 0f, 55.4f, -5.7f, 80f, -15.9f)
                lineToRelative(0f, -0.2f)
                lineToRelative(0f, -72.2f)
                curveToRelative(-14.4f, 9.6f, -30.6f, 16.7f, -48f, 20.7f)
                lineToRelative(0f, -257.9f)
                curveToRelative(37.3f, -13.2f, 64f, -48.7f, 64f, -90.5f)
                curveToRelative(0f, -53f, -43f, -96f, -96f, -96f)
                close()
                moveToRelative(272f, 304.1f)
                lineToRelative(0f, 47.9f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -47.9f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                close()
                moveTo(416.5f, 400f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(128f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -20.9f, -13.4f, -38.7f, -32f, -45.3f)
                lineToRelative(0f, -50.6f)
                curveToRelative(0f, -44.2f, -35.8f, -80f, -80f, -80f)
                reflectiveCurveToRelative(-80f, 35.8f, -80f, 80f)
                lineToRelative(0f, 50.6f)
                curveToRelative(-18.6f, 6.6f, -32f, 24.4f, -32f, 45.3f)
                close()
            }
        }.build()
        return _AnchorLock!!
    }

@Suppress("ObjectPropertyName")
private var _AnchorLock: ImageVector? = null
