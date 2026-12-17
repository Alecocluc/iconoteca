package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.LocationPinLock: ImageVector
    get() {
        if (_LocationPinLock != null) {
            return _LocationPinLock!!
        }
        _LocationPinLock = ImageVector.Builder(
            name = "LocationPinLock",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 188.6f)
                curveTo(0f, 84.4f, 86f, 0f, 192f, 0f)
                curveTo(294.1f, 0f, 377.6f, 78.3f, 383.6f, 177f)
                curveTo(320.7f, 185.1f, 272f, 238.8f, 272f, 304f)
                lineToRelative(0f, 24.4f)
                curveToRelative(-19.6f, 17.6f, -32f, 43.1f, -32f, 71.5f)
                lineToRelative(0f, 75.7f)
                curveToRelative(-9.9f, 11.6f, -18.9f, 21.7f, -26.4f, 29.8f)
                curveToRelative(-11.8f, 12.8f, -31.5f, 12.8f, -43.3f, 0f)
                curveToRelative(-50.2f, -54.5f, -170.4f, -197.5f, -170.4f, -316.8f)
                close()
                moveTo(192f, 256f)
                arcToRelative(64f, 64f, 0f, true, false, 0f, -128f)
                arcToRelative(64f, 64f, 0f, true, false, 0f, 128f)
                close()
                moveToRelative(240f, 48.1f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 47.9f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -47.9f)
                close()
                moveTo(288f, 400f)
                curveToRelative(0f, -20.9f, 13.4f, -38.7f, 32f, -45.3f)
                lineToRelative(0f, -50.6f)
                curveToRelative(0f, -44.2f, 35.8f, -80f, 80f, -80f)
                reflectiveCurveToRelative(80f, 35.8f, 80f, 80f)
                lineToRelative(0f, 50.6f)
                curveToRelative(18.6f, 6.6f, 32f, 24.4f, 32f, 45.3f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-128f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -96f)
                close()
            }
        }.build()
        return _LocationPinLock!!
    }

@Suppress("ObjectPropertyName")
private var _LocationPinLock: ImageVector? = null
