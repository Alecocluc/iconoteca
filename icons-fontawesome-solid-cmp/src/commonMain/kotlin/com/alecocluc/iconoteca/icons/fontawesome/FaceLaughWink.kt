package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FaceLaughWink: ImageVector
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
                moveTo(256f, 512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, -512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, 512f)
                close()
                moveTo(101.6f, 314f)
                curveToRelative(-3.7f, -13.7f, 7.5f, -26f, 21.7f, -26f)
                lineToRelative(265.4f, 0f)
                curveToRelative(14.2f, 0f, 25.4f, 12.3f, 21.7f, 26f)
                curveToRelative(-18.5f, 68f, -80.6f, 118f, -154.4f, 118f)
                reflectiveCurveTo(120f, 382f, 101.6f, 314f)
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
