package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.RoadLock: ImageVector
    get() {
        if (_RoadLock != null) {
            return _RoadLock!!
        }
        _RoadLock = ImageVector.Builder(
            name = "RoadLock",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 32f)
                lineToRelative(-76.3f, 0f)
                curveToRelative(-29.4f, 0f, -55.1f, 20.1f, -62.1f, 48.6f)
                lineTo(33.4f, 420.5f)
                curveTo(25.9f, 450.7f, 48.8f, 480f, 80f, 480f)
                lineToRelative(175.9f, 0f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                curveToRelative(6.1f, 0f, 11.8f, 1.7f, 16.7f, 4.7f)
                curveToRelative(2.8f, -23.9f, 14.3f, -45.1f, 31.4f, -60.3f)
                lineToRelative(0f, -24.4f)
                curveToRelative(0f, -70.7f, 57.3f, -128f, 128f, -128f)
                curveToRelative(6.2f, 0f, 12.4f, 0.4f, 18.4f, 1.3f)
                lineTo(458.5f, 80.6f)
                curveTo(451.4f, 52.1f, 425.8f, 32f, 396.3f, 32f)
                lineToRelative(-76.4f, 0f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -64f)
                close()
                moveToRelative(64f, 192f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                close()
                moveToRelative(176f, 80.1f)
                lineToRelative(0f, 47.9f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -47.9f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                close()
                moveTo(352f, 400f)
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
        return _RoadLock!!
    }

@Suppress("ObjectPropertyName")
private var _RoadLock: ImageVector? = null
