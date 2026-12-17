package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Chess: ImageVector
    get() {
        if (_Chess != null) {
            return _Chess!!
        }
        _Chess = ImageVector.Builder(
            name = "Chess",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168f, 56f)
                lineToRelative(0f, 40f)
                lineToRelative(-78.1f, 0f)
                curveToRelative(-14.3f, 0f, -25.9f, 11.6f, -25.9f, 25.9f)
                curveToRelative(0f, 4f, 0.9f, 8f, 2.7f, 11.6f)
                lineToRelative(33.4f, 66.8f)
                curveToRelative(-11.4f, 1.8f, -20.2f, 11.7f, -20.2f, 23.7f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(5.6f, 0f)
                lineToRelative(-13.6f, 136f)
                lineToRelative(-56.2f, 70.3f)
                curveToRelative(-5f, 6.3f, -7.8f, 14.1f, -7.8f, 22.2f)
                curveToRelative(0f, 19.6f, 15.9f, 35.5f, 35.5f, 35.5f)
                lineToRelative(248.9f, 0f)
                curveToRelative(19.6f, 0f, 35.5f, -15.9f, 35.5f, -35.5f)
                curveToRelative(0f, -8.1f, -2.7f, -15.9f, -7.8f, -22.2f)
                lineTo(288f, 384f)
                lineTo(274.4f, 248f)
                lineTo(280f, 248f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                curveToRelative(0f, -11.9f, -8.7f, -21.9f, -20.2f, -23.7f)
                lineToRelative(33.4f, -66.8f)
                curveToRelative(1.8f, -3.6f, 2.7f, -7.6f, 2.7f, -11.6f)
                curveToRelative(0f, -14.3f, -11.6f, -25.9f, -25.9f, -25.9f)
                lineToRelative(-78.1f, 0f)
                lineToRelative(0f, -40f)
                lineToRelative(16f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveTo(245.3f, 8f, 232f, 8f)
                lineToRelative(-16f, 0f)
                lineToRelative(0f, -16f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveTo(168f, -21.3f, 168f, -8f)
                lineToRelative(0f, 16f)
                lineToRelative(-16f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(16f, 0f)
                close()
                moveTo(325.8f, 279.6f)
                lineToRelative(8.5f, 85.5f)
                lineToRelative(47.4f, 59.2f)
                lineToRelative(4.2f, 5.7f)
                curveToRelative(9.2f, 13.7f, 14.1f, 29.9f, 14.1f, 46.5f)
                curveToRelative(0f, 12.7f, -2.8f, 24.8f, -7.9f, 35.5f)
                lineToRelative(83.1f, 0f)
                curveToRelative(20.3f, 0f, 36.8f, -16.5f, 36.8f, -36.8f)
                curveToRelative(0f, -7.3f, -2.2f, -14.4f, -6.2f, -20.4f)
                lineToRelative(-25.8f, -38.7f)
                lineToRelative(0f, -64f)
                lineToRelative(13.3f, -13.3f)
                curveToRelative(12f, -12f, 18.7f, -28.3f, 18.7f, -45.3f)
                lineTo(512f, 192f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 16f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, -16f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 22.4f, -10.2f, 42.4f, -26.2f, 55.6f)
                close()
            }
        }.build()
        return _Chess!!
    }

@Suppress("ObjectPropertyName")
private var _Chess: ImageVector? = null
