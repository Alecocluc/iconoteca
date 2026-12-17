package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.ChessRook: ImageVector
    get() {
        if (_ChessRook != null) {
            return _ChessRook!!
        }
        _ChessRook = ImageVector.Builder(
            name = "ChessRook",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(352f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 138.7f)
                curveToRelative(0f, 13.8f, -4.5f, 27.3f, -12.8f, 38.4f)
                lineToRelative(-35.2f, 46.9f)
                lineToRelative(0f, 112f)
                lineToRelative(40.8f, 68.1f)
                curveToRelative(4.7f, 7.8f, 7.2f, 16.7f, 7.2f, 25.8f)
                curveToRelative(0f, 27.7f, -22.4f, 50.1f, -50.1f, 50.1f)
                lineTo(50.1f, 512f)
                curveToRelative(-27.7f, 0f, -50.1f, -22.4f, -50.1f, -50.1f)
                curveToRelative(0f, -9.1f, 2.5f, -18f, 7.2f, -25.8f)
                lineTo(48f, 368f)
                lineTo(48f, 256f)
                lineTo(12.8f, 209.1f)
                curveTo(4.5f, 198f, 0f, 184.5f, 0f, 170.7f)
                lineTo(0f, 32f)
                curveTo(0f, 14.3f, 14.3f, 0f, 32f, 0f)
                lineTo(352f, 0f)
                close()
                moveTo(48.3f, 460.8f)
                lineToRelative(-0.3f, 1.1f)
                curveToRelative(0f, 1.2f, 1f, 2.1f, 2.1f, 2.1f)
                lineToRelative(283.8f, 0f)
                curveToRelative(1.2f, 0f, 2.1f, -1f, 2.1f, -2.1f)
                lineToRelative(-0.3f, -1.1f)
                lineToRelative(-36.5f, -60.8f)
                lineToRelative(-214.4f, 0f)
                lineToRelative(-36.5f, 60.8f)
                close()
                moveTo(48f, 170.7f)
                curveToRelative(0f, 2.6f, 0.6f, 5.1f, 1.8f, 7.4f)
                lineToRelative(1.4f, 2.2f)
                lineToRelative(0f, 0f)
                lineToRelative(35.2f, 46.9f)
                lineToRelative(9.6f, 12.8f)
                lineToRelative(0f, 112f)
                lineToRelative(192f, 0f)
                lineToRelative(0f, -112f)
                lineToRelative(9.6f, -12.8f)
                lineToRelative(35.2f, -46.9f)
                lineToRelative(0f, 0f)
                lineToRelative(1.4f, -2.2f)
                curveToRelative(1.2f, -2.3f, 1.8f, -4.8f, 1.8f, -7.4f)
                lineToRelative(0f, -122.7f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, 24f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -24f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, 24f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -24f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, 122.7f)
                close()
            }
        }.build()
        return _ChessRook!!
    }

@Suppress("ObjectPropertyName")
private var _ChessRook: ImageVector? = null
