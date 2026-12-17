package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.LocationCrosshairs: ImageVector
    get() {
        if (_LocationCrosshairs != null) {
            return _LocationCrosshairs!!
        }
        _LocationCrosshairs = ImageVector.Builder(
            name = "LocationCrosshairs",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, -16f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 18.3f)
                curveToRelative(98.1f, 14f, 175.7f, 91.6f, 189.7f, 189.7f)
                lineToRelative(18.3f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-18.3f, 0f)
                curveToRelative(-14f, 98.1f, -91.6f, 175.7f, -189.7f, 189.7f)
                lineToRelative(0f, 18.3f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -18.3f)
                curveTo(157.9f, 463.7f, 80.3f, 386.1f, 66.3f, 288f)
                lineTo(48f, 288f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(18.3f, 0f)
                curveTo(80.3f, 125.9f, 157.9f, 48.3f, 256f, 34.3f)
                lineTo(256f, 16f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                close()
                moveTo(128f, 256f)
                arcToRelative(160f, 160f, 0f, true, false, 320f, 0f)
                arcToRelative(160f, 160f, 0f, true, false, -320f, 0f)
                close()
                moveToRelative(160f, -96f)
                arcToRelative(96f, 96f, 0f, true, true, 0f, 192f)
                arcToRelative(96f, 96f, 0f, true, true, 0f, -192f)
                close()
            }
        }.build()
        return _LocationCrosshairs!!
    }

@Suppress("ObjectPropertyName")
private var _LocationCrosshairs: ImageVector? = null
