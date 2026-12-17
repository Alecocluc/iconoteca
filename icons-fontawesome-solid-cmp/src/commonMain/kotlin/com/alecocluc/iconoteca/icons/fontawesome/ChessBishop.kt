package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ChessBishop: ImageVector
    get() {
        if (_ChessBishop != null) {
            return _ChessBishop!!
        }
        _ChessBishop = ImageVector.Builder(
            name = "ChessBishop",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 384f)
                lineTo(48.3f, 368.3f)
                curveTo(17.4f, 337.4f, 0f, 295.4f, 0f, 251.7f)
                curveTo(0f, 213.1f, 13.5f, 175.8f, 38.2f, 146.1f)
                lineTo(106.7f, 64f)
                lineTo(96f, 64f)
                curveTo(78.3f, 64f, 64f, 49.7f, 64f, 32f)
                reflectiveCurveTo(78.3f, 0f, 96f, 0f)
                lineTo(224f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-10.7f, 0f)
                lineToRelative(47.6f, 57.1f)
                lineToRelative(-85.9f, 85.9f)
                curveToRelative(-9.4f, 9.4f, -9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(24.6f, 9.4f, 33.9f, 0f)
                lineToRelative(82.3f, -82.3f)
                curveToRelative(18.7f, 27.3f, 28.7f, 59.7f, 28.7f, 93f)
                curveToRelative(0f, 43.7f, -17.4f, 85.7f, -48.3f, 116.6f)
                lineTo(256f, 384f)
                lineTo(312.2f, 454.3f)
                curveToRelative(5f, 6.3f, 7.8f, 14.1f, 7.8f, 22.2f)
                curveToRelative(0f, 19.6f, -15.9f, 35.5f, -35.5f, 35.5f)
                lineTo(35.5f, 512f)
                curveToRelative(-19.6f, 0f, -35.5f, -15.9f, -35.5f, -35.5f)
                curveToRelative(0f, -8.1f, 2.7f, -15.9f, 7.8f, -22.2f)
                lineTo(64f, 384f)
                close()
            }
        }.build()
        return _ChessBishop!!
    }

@Suppress("ObjectPropertyName")
private var _ChessBishop: ImageVector? = null
