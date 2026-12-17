package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Shuffle: ImageVector
    get() {
        if (_Shuffle != null) {
            return _Shuffle!!
        }
        _Shuffle = ImageVector.Builder(
            name = "Shuffle",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(403.8f, 34.4f)
                curveToRelative(12f, -5f, 25.7f, -2.2f, 34.9f, 6.9f)
                lineToRelative(64f, 64f)
                curveToRelative(6f, 6f, 9.4f, 14.1f, 9.4f, 22.6f)
                reflectiveCurveToRelative(-3.4f, 16.6f, -9.4f, 22.6f)
                lineToRelative(-64f, 64f)
                curveToRelative(-9.2f, 9.2f, -22.9f, 11.9f, -34.9f, 6.9f)
                reflectiveCurveTo(384f, 204.9f, 384f, 192f)
                lineToRelative(0f, -32f)
                lineToRelative(-32f, 0f)
                curveToRelative(-10.1f, 0f, -19.6f, 4.7f, -25.6f, 12.8f)
                lineToRelative(-32.4f, 43.2f)
                lineToRelative(-40f, -53.3f)
                lineToRelative(21.2f, -28.3f)
                curveTo(293.3f, 110.2f, 321.8f, 96f, 352f, 96f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -12.9f, 7.8f, -24.6f, 19.8f, -29.6f)
                close()
                moveTo(154f, 296f)
                lineToRelative(40f, 53.3f)
                lineToRelative(-21.2f, 28.3f)
                curveTo(154.7f, 401.8f, 126.2f, 416f, 96f, 416f)
                lineToRelative(-64f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(64f, 0f)
                curveToRelative(10.1f, 0f, 19.6f, -4.7f, 25.6f, -12.8f)
                lineTo(154f, 296f)
                close()
                moveTo(438.6f, 470.6f)
                curveToRelative(-9.2f, 9.2f, -22.9f, 11.9f, -34.9f, 6.9f)
                reflectiveCurveTo(384f, 460.9f, 384f, 448f)
                lineToRelative(0f, -32f)
                lineToRelative(-32f, 0f)
                curveToRelative(-30.2f, 0f, -58.7f, -14.2f, -76.8f, -38.4f)
                lineTo(121.6f, 172.8f)
                curveToRelative(-6f, -8.1f, -15.5f, -12.8f, -25.6f, -12.8f)
                lineToRelative(-64f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveTo(14.3f, 96f, 32f, 96f)
                lineToRelative(64f, 0f)
                curveToRelative(30.2f, 0f, 58.7f, 14.2f, 76.8f, 38.4f)
                lineTo(326.4f, 339.2f)
                curveToRelative(6f, 8.1f, 15.5f, 12.8f, 25.6f, 12.8f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -12.9f, 7.8f, -24.6f, 19.8f, -29.6f)
                reflectiveCurveToRelative(25.7f, -2.2f, 34.9f, 6.9f)
                lineToRelative(64f, 64f)
                curveToRelative(6f, 6f, 9.4f, 14.1f, 9.4f, 22.6f)
                reflectiveCurveToRelative(-3.4f, 16.6f, -9.4f, 22.6f)
                lineToRelative(-64f, 64f)
                close()
            }
        }.build()
        return _Shuffle!!
    }

@Suppress("ObjectPropertyName")
private var _Shuffle: ImageVector? = null
