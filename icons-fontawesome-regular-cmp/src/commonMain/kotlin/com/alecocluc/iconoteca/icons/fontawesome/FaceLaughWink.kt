package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.FaceLaughWink: ImageVector
    get() {
        if (_FaceLaughWink != null) {
            return _FaceLaughWink!!
        }
        _FaceLaughWink = ImageVector.Builder(
            name = "FaceLaughWink",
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
                moveToRelative(118.3f, 58.2f)
                curveToRelative(-4.2f, -13.7f, 7.1f, -26.2f, 21.4f, -26.2f)
                lineToRelative(232.6f, 0f)
                curveToRelative(14.3f, 0f, 25.6f, 12.5f, 21.4f, 26.2f)
                curveToRelative(-18f, 58.9f, -72.9f, 101.8f, -137.7f, 101.8f)
                reflectiveCurveTo(136.3f, 373.1f, 118.3f, 314.2f)
                close()
                moveTo(144f, 192f)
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
        return _FaceLaughWink!!
    }

@Suppress("ObjectPropertyName")
private var _FaceLaughWink: ImageVector? = null
