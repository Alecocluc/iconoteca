package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.Comments: ImageVector
    get() {
        if (_Comments != null) {
            return _Comments!!
        }
        _Comments = ImageVector.Builder(
            name = "Comments",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(76.2f, 258.7f)
                curveToRelative(6.1f, -15.2f, 4f, -32.6f, -5.6f, -45.9f)
                curveToRelative(-14.5f, -20.1f, -22.6f, -43.7f, -22.6f, -68.8f)
                curveToRelative(0f, -66.8f, 60.5f, -128f, 144f, -128f)
                reflectiveCurveToRelative(144f, 61.2f, 144f, 128f)
                reflectiveCurveToRelative(-60.5f, 128f, -144f, 128f)
                curveToRelative(-15.9f, 0f, -31.1f, -2.3f, -45.3f, -6.5f)
                curveToRelative(-10.3f, -3.1f, -21.4f, -2.5f, -31.4f, 1.5f)
                lineToRelative(-50.4f, 20.2f)
                lineToRelative(11.4f, -28.5f)
                close()
                moveTo(0f, 144f)
                curveToRelative(0f, 35.8f, 11.6f, 69.1f, 31.7f, 96.8f)
                lineTo(1.9f, 315.2f)
                curveToRelative(-1.3f, 3.2f, -1.9f, 6.6f, -1.9f, 10f)
                curveToRelative(0f, 14.8f, 12f, 26.8f, 26.8f, 26.8f)
                curveToRelative(3.4f, 0f, 6.8f, -0.7f, 10f, -1.9f)
                lineToRelative(96.3f, -38.5f)
                curveToRelative(18.6f, 5.5f, 38.4f, 8.4f, 58.9f, 8.4f)
                curveToRelative(106f, 0f, 192f, -78.8f, 192f, -176f)
                reflectiveCurveTo(298f, -32f, 192f, -32f)
                reflectiveCurveTo(0f, 46.8f, 0f, 144f)
                close()
                moveTo(384f, 512f)
                curveToRelative(20.6f, 0f, 40.3f, -3f, 58.9f, -8.4f)
                lineToRelative(96.3f, 38.5f)
                curveToRelative(3.2f, 1.3f, 6.6f, 1.9f, 10f, 1.9f)
                curveToRelative(14.8f, 0f, 26.8f, -12f, 26.8f, -26.8f)
                curveToRelative(0f, -3.4f, -0.7f, -6.8f, -1.9f, -10f)
                lineToRelative(-29.7f, -74.4f)
                curveToRelative(20f, -27.8f, 31.7f, -61.1f, 31.7f, -96.8f)
                curveToRelative(0f, -82.4f, -61.7f, -151.5f, -145f, -170.7f)
                curveToRelative(-1.6f, 16.3f, -5.1f, 31.9f, -10.1f, 46.9f)
                curveToRelative(63.9f, 14.8f, 107.2f, 67.3f, 107.2f, 123.9f)
                curveToRelative(0f, 25.1f, -8.1f, 48.7f, -22.6f, 68.8f)
                curveToRelative(-9.6f, 13.3f, -11.7f, 30.6f, -5.6f, 45.9f)
                lineToRelative(11.4f, 28.5f)
                lineToRelative(-50.4f, -20.2f)
                curveToRelative(-10f, -4f, -21.1f, -4.5f, -31.4f, -1.5f)
                curveToRelative(-14.2f, 4.2f, -29.4f, 6.5f, -45.3f, 6.5f)
                curveToRelative(-72.2f, 0f, -127.1f, -45.7f, -140.7f, -101.2f)
                curveToRelative(-15.6f, 3.2f, -31.7f, 5f, -48.1f, 5.2f)
                curveToRelative(16.4f, 81.9f, 94.7f, 144f, 188.8f, 144f)
                close()
            }
        }.build()
        return _Comments!!
    }

@Suppress("ObjectPropertyName")
private var _Comments: ImageVector? = null
