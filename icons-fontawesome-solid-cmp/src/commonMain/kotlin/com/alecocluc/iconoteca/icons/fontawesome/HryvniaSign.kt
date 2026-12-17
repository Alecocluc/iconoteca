package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HryvniaSign: ImageVector
    get() {
        if (_HryvniaSign != null) {
            return _HryvniaSign!!
        }
        _HryvniaSign = ImageVector.Builder(
            name = "HryvniaSign",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(336f, 149.4f)
                curveTo(336f, 77f, 268.5f, 23.5f, 198f, 40.1f)
                lineTo(93.2f, 64.9f)
                curveTo(76f, 68.9f, 65.4f, 86.2f, 69.4f, 103.4f)
                reflectiveCurveToRelative(21.3f, 27.9f, 38.5f, 23.8f)
                lineToRelative(104.8f, -24.7f)
                curveToRelative(30.3f, -7.1f, 59.3f, 15.8f, 59.3f, 46.9f)
                curveToRelative(0f, 17.6f, -9.6f, 33.8f, -25f, 42.3f)
                lineToRelative(-0.7f, 0.4f)
                lineToRelative(-222.3f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(336f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-32.4f, 0f)
                curveToRelative(5.5f, -13.3f, 8.4f, -27.8f, 8.4f, -42.6f)
                close()
                moveTo(360f, 272f)
                lineTo(24f, 272f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(33.3f, 0f)
                curveToRelative(-6.1f, 13.4f, -9.3f, 28.1f, -9.3f, 43.3f)
                curveToRelative(0f, 64.1f, 56.9f, 113.4f, 120.4f, 104.2f)
                lineToRelative(137.9f, -19.9f)
                curveToRelative(17.5f, -2.5f, 29.6f, -18.7f, 27.1f, -36.2f)
                reflectiveCurveToRelative(-18.8f, -29.6f, -36.2f, -27.1f)
                lineTo(159.2f, 404.2f)
                curveToRelative(-24.9f, 3.6f, -47.2f, -15.7f, -47.2f, -40.9f)
                curveToRelative(0f, -15.1f, 8.2f, -28.9f, 21.4f, -36.2f)
                lineToRelative(13f, -7.1f)
                lineToRelative(213.6f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                close()
            }
        }.build()
        return _HryvniaSign!!
    }

@Suppress("ObjectPropertyName")
private var _HryvniaSign: ImageVector? = null
