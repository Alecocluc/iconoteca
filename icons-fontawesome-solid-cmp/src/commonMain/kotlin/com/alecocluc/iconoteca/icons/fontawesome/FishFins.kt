package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FishFins: ImageVector
    get() {
        if (_FishFins != null) {
            return _FishFins!!
        }
        _FishFins = ImageVector.Builder(
            name = "FishFins",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(275.2f, 38.4f)
                curveToRelative(-10.6f, -8f, -25f, -8.5f, -36.3f, -1.5f)
                reflectiveCurveTo(222f, 57.3f, 224.6f, 70.3f)
                lineToRelative(9.7f, 48.6f)
                curveToRelative(-19.4f, 9f, -36.9f, 19.9f, -52.4f, 31.5f)
                curveToRelative(-15.3f, 11.5f, -29f, 23.9f, -40.7f, 36.3f)
                lineTo(48.1f, 132.4f)
                curveToRelative(-12.5f, -7.3f, -28.4f, -5.3f, -38.7f, 4.9f)
                reflectiveCurveToRelative(-12.4f, 26f, -5.3f, 38.6f)
                lineTo(50f, 256f)
                lineTo(4.2f, 336.1f)
                curveToRelative(-7.2f, 12.6f, -5f, 28.4f, 5.3f, 38.6f)
                reflectiveCurveToRelative(26.1f, 12.2f, 38.7f, 4.9f)
                lineToRelative(93.1f, -54.3f)
                curveToRelative(11.8f, 12.3f, 25.4f, 24.8f, 40.7f, 36.3f)
                curveToRelative(15.5f, 11.6f, 33f, 22.5f, 52.4f, 31.5f)
                lineToRelative(-9.7f, 48.6f)
                curveToRelative(-2.6f, 13f, 3.1f, 26.3f, 14.3f, 33.3f)
                reflectiveCurveToRelative(25.6f, 6.5f, 36.3f, -1.5f)
                lineToRelative(77.6f, -58.2f)
                curveToRelative(54.9f, -4f, 101.5f, -27f, 137.2f, -53.8f)
                curveToRelative(39.2f, -29.4f, 67.2f, -64.7f, 81.6f, -89.5f)
                curveToRelative(5.8f, -9.9f, 5.8f, -22.2f, 0f, -32.1f)
                curveToRelative(-14.4f, -24.8f, -42.5f, -60.1f, -81.6f, -89.5f)
                curveToRelative(-35.8f, -26.8f, -82.3f, -49.8f, -137.2f, -53.8f)
                lineTo(275.2f, 38.4f)
                close()
                moveTo(384f, 256f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
            }
        }.build()
        return _FishFins!!
    }

@Suppress("ObjectPropertyName")
private var _FishFins: ImageVector? = null
