package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FaceGrinWink: ImageVector
    get() {
        if (_FaceGrinWink != null) {
            return _FaceGrinWink!!
        }
        _FaceGrinWink = ImageVector.Builder(
            name = "FaceGrinWink",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, -512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, 512f)
                close()
                moveTo(386.7f, 308.9f)
                curveToRelative(11.9f, -3.7f, 23.9f, 6.3f, 19.6f, 18.1f)
                curveToRelative(-22.4f, 61.3f, -81.3f, 105.1f, -150.3f, 105.1f)
                reflectiveCurveTo(128.1f, 388.2f, 105.7f, 326.9f)
                curveToRelative(-4.3f, -11.8f, 7.7f, -21.8f, 19.6f, -18.1f)
                curveToRelative(39.2f, 12.2f, 83.7f, 19.1f, 130.7f, 19.1f)
                reflectiveCurveToRelative(91.5f, -6.9f, 130.7f, -19.1f)
                close()
                moveTo(328f, 196f)
                curveToRelative(-11f, 0f, -20f, 9f, -20f, 20f)
                reflectiveCurveToRelative(-9f, 20f, -20f, 20f)
                reflectiveCurveToRelative(-20f, -9f, -20f, -20f)
                curveToRelative(0f, -33.1f, 26.9f, -60f, 60f, -60f)
                lineToRelative(16f, 0f)
                curveToRelative(33.1f, 0f, 60f, 26.9f, 60f, 60f)
                curveToRelative(0f, 11f, -9f, 20f, -20f, 20f)
                reflectiveCurveToRelative(-20f, -9f, -20f, -20f)
                reflectiveCurveToRelative(-9f, -20f, -20f, -20f)
                lineToRelative(-16f, 0f)
                close()
                moveTo(176f, 176f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
            }
        }.build()
        return _FaceGrinWink!!
    }

@Suppress("ObjectPropertyName")
private var _FaceGrinWink: ImageVector? = null
