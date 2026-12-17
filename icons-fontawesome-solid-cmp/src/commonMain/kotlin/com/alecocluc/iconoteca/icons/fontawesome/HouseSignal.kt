package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HouseSignal: ImageVector
    get() {
        if (_HouseSignal != null) {
            return _HouseSignal!!
        }
        _HouseSignal = ImageVector.Builder(
            name = "HouseSignal",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(515.9f, 240f)
                lineToRelative(-19.9f, 0f)
                lineToRelative(0f, 144f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineToRelative(-137f, 0f)
                curveToRelative(-24f, -91.7f, -93.5f, -165f, -183f, -194.3f)
                lineToRelative(0f, -13.7f)
                lineToRelative(-19.9f, 0f)
                curveToRelative(-15.5f, 0f, -28.1f, -12.6f, -28.1f, -28.1f)
                curveToRelative(0f, -7.6f, 3.1f, -14.9f, 8.6f, -20.2f)
                lineTo(276.5f, -4.9f)
                curveTo(283.9f, -12f, 293.7f, -16f, 304f, -16f)
                reflectiveCurveToRelative(20.1f, 4f, 27.5f, 11.1f)
                lineTo(535.4f, 191.7f)
                curveToRelative(5.5f, 5.3f, 8.6f, 12.6f, 8.6f, 20.2f)
                curveToRelative(0f, 15.5f, -12.6f, 28.1f, -28.1f, 28.1f)
                close()
                moveTo(280f, 192f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(48f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                lineToRelative(-48f, 0f)
                close()
                moveTo(24f, 288f)
                curveToRelative(128.1f, 0f, 232f, 103.9f, 232f, 232f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                curveToRelative(0f, -101.6f, -82.4f, -184f, -184f, -184f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                close()
                moveToRelative(8f, 192f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
                moveTo(0f, 408f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                curveToRelative(75.1f, 0f, 136f, 60.9f, 136f, 136f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                curveToRelative(0f, -48.6f, -39.4f, -88f, -88f, -88f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                close()
            }
        }.build()
        return _HouseSignal!!
    }

@Suppress("ObjectPropertyName")
private var _HouseSignal: ImageVector? = null
