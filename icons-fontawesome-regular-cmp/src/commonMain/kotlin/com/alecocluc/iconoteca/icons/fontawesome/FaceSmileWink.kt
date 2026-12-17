package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.FaceSmileWink: ImageVector
    get() {
        if (_FaceSmileWink != null) {
            return _FaceSmileWink!!
        }
        _FaceSmileWink = ImageVector.Builder(
            name = "FaceSmileWink",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(464f, 256f)
                arcToRelative(208f, 208f, 0f, true, false, -416f, 0f)
                arcToRelative(208f, 208f, 0f, true, false, 416f, 0f)
                close()
                moveTo(0f, 256f)
                arcToRelative(256f, 256f, 0f, true, true, 512f, 0f)
                arcToRelative(256f, 256f, 0f, true, true, -512f, 0f)
                close()
                moveToRelative(177.3f, 63.4f)
                curveTo(192.3f, 335f, 218.4f, 352f, 256f, 352f)
                reflectiveCurveToRelative(63.7f, -17f, 78.7f, -32.6f)
                curveToRelative(9.2f, -9.6f, 24.4f, -9.9f, 33.9f, -0.7f)
                reflectiveCurveToRelative(9.9f, 24.4f, 0.7f, 33.9f)
                curveToRelative(-22.1f, 23f, -60f, 47.4f, -113.3f, 47.4f)
                reflectiveCurveToRelative(-91.2f, -24.4f, -113.3f, -47.4f)
                curveToRelative(-9.2f, -9.6f, -8.9f, -24.8f, 0.7f, -33.9f)
                reflectiveCurveToRelative(24.8f, -8.9f, 33.9f, 0.7f)
                close()
                moveTo(144f, 208f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
                moveToRelative(164f, 8f)
                curveToRelative(0f, 11f, -9f, 20f, -20f, 20f)
                reflectiveCurveToRelative(-20f, -9f, -20f, -20f)
                curveToRelative(0f, -33.1f, 26.9f, -60f, 60f, -60f)
                lineToRelative(16f, 0f)
                curveToRelative(33.1f, 0f, 60f, 26.9f, 60f, 60f)
                curveToRelative(0f, 11f, -9f, 20f, -20f, 20f)
                reflectiveCurveToRelative(-20f, -9f, -20f, -20f)
                reflectiveCurveToRelative(-9f, -20f, -20f, -20f)
                lineToRelative(-16f, 0f)
                curveToRelative(-11f, 0f, -20f, 9f, -20f, 20f)
                close()
            }
        }.build()
        return _FaceSmileWink!!
    }

@Suppress("ObjectPropertyName")
private var _FaceSmileWink: ImageVector? = null
