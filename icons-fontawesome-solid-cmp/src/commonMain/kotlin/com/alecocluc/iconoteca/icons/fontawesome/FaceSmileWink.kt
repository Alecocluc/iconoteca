package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FaceSmileWink: ImageVector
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
                moveTo(256f, 512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, -512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, 512f)
                close()
                moveTo(165.4f, 321.9f)
                curveToRelative(20.4f, 28f, 53.4f, 46.1f, 90.6f, 46.1f)
                reflectiveCurveToRelative(70.2f, -18.1f, 90.6f, -46.1f)
                curveToRelative(7.8f, -10.7f, 22.8f, -13.1f, 33.5f, -5.3f)
                reflectiveCurveToRelative(13.1f, 22.8f, 5.3f, 33.5f)
                curveTo(356.3f, 390f, 309.2f, 416f, 256f, 416f)
                reflectiveCurveToRelative(-100.3f, -26f, -129.4f, -65.9f)
                curveToRelative(-7.8f, -10.7f, -5.4f, -25.7f, 5.3f, -33.5f)
                reflectiveCurveToRelative(25.7f, -5.4f, 33.5f, 5.3f)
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
