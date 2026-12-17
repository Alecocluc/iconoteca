package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Bomb: ImageVector
    get() {
        if (_Bomb != null) {
            return _Bomb!!
        }
        _Bomb = ImageVector.Builder(
            name = "Bomb",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, -16f)
                curveToRelative(6.9f, 0f, 13f, 4.4f, 15.2f, 10.9f)
                lineToRelative(13.5f, 40.4f)
                lineToRelative(40.4f, 13.5f)
                curveTo(555.6f, 51f, 560f, 57.1f, 560f, 64f)
                reflectiveCurveToRelative(-4.4f, 13f, -10.9f, 15.2f)
                lineToRelative(-40.4f, 13.5f)
                lineToRelative(-13.5f, 40.4f)
                curveTo(493f, 139.6f, 486.9f, 144f, 480f, 144f)
                reflectiveCurveToRelative(-13f, -4.4f, -15.2f, -10.9f)
                lineToRelative(-13.5f, -40.4f)
                lineToRelative(-40.4f, -13.5f)
                curveTo(404.4f, 77f, 400f, 70.9f, 400f, 64f)
                reflectiveCurveToRelative(4.4f, -13f, 10.9f, -15.2f)
                lineToRelative(40.4f, -13.5f)
                lineToRelative(13.5f, -40.4f)
                curveTo(467f, -11.6f, 473.1f, -16f, 480f, -16f)
                close()
                moveTo(321.4f, 97.4f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                lineToRelative(80f, 80f)
                curveToRelative(12.5f, 12.5f, 12.5f, 32.8f, 0f, 45.3f)
                lineToRelative(-10.9f, 10.9f)
                curveToRelative(7.9f, 22f, 12.2f, 45.7f, 12.2f, 70.5f)
                curveToRelative(0f, 114.9f, -93.1f, 208f, -208f, 208f)
                reflectiveCurveTo(32f, 418.9f, 32f, 304f)
                reflectiveCurveTo(125.1f, 96f, 240f, 96f)
                curveToRelative(24.7f, 0f, 48.5f, 4.3f, 70.5f, 12.3f)
                lineToRelative(10.9f, -10.9f)
                close()
                moveTo(144f, 304f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                curveToRelative(-79.5f, 0f, -144f, 64.5f, -144f, 144f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                close()
            }
        }.build()
        return _Bomb!!
    }

@Suppress("ObjectPropertyName")
private var _Bomb: ImageVector? = null
