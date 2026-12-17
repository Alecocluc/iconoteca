package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TruckMoving: ImageVector
    get() {
        if (_TruckMoving != null) {
            return _TruckMoving!!
        }
        _TruckMoving = ImageVector.Builder(
            name = "TruckMoving",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 424f)
                curveToRelative(0f, 48.6f, 39.4f, 88f, 88f, 88f)
                curveToRelative(25.2f, 0f, 48f, -10.6f, 64f, -27.6f)
                curveToRelative(16f, 17f, 38.8f, 27.6f, 64f, 27.6f)
                curveToRelative(40.3f, 0f, 74.2f, -27.1f, 84.7f, -64f)
                lineToRelative(134.6f, 0f)
                curveToRelative(10.4f, 36.9f, 44.4f, 64f, 84.7f, 64f)
                curveToRelative(43f, 0f, 78.9f, -30.9f, 86.5f, -71.7f)
                curveToRelative(20f, -10.8f, 33.5f, -32f, 33.5f, -56.3f)
                lineToRelative(0f, -146.7f)
                curveToRelative(0f, -17f, -6.7f, -33.3f, -18.7f, -45.3f)
                lineTo(576f, 146.7f)
                curveToRelative(-12f, -12f, -28.3f, -18.7f, -45.3f, -18.7f)
                lineToRelative(-50.7f, 0f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                close()
                moveTo(480f, 192f)
                lineToRelative(50.7f, 0f)
                lineToRelative(45.3f, 45.3f)
                lineToRelative(0f, 50.7f)
                lineToRelative(-96f, 0f)
                lineToRelative(0f, -96f)
                close()
                moveTo(88f, 384f)
                arcToRelative(40f, 40f, 0f, true, true, 0f, 80f)
                arcToRelative(40f, 40f, 0f, true, true, 0f, -80f)
                close()
                moveToRelative(392f, 40f)
                arcToRelative(40f, 40f, 0f, true, true, 80f, 0f)
                arcToRelative(40f, 40f, 0f, true, true, -80f, 0f)
                close()
                moveTo(216f, 384f)
                arcToRelative(40f, 40f, 0f, true, true, 0f, 80f)
                arcToRelative(40f, 40f, 0f, true, true, 0f, -80f)
                close()
            }
        }.build()
        return _TruckMoving!!
    }

@Suppress("ObjectPropertyName")
private var _TruckMoving: ImageVector? = null
