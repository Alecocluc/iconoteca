package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ChessKing: ImageVector
    get() {
        if (_ChessKing != null) {
            return _ChessKing!!
        }
        _ChessKing = ImageVector.Builder(
            name = "ChessKing",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, -32f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 32f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(153.8f, 0f)
                curveToRelative(21.1f, 0f, 38.2f, 17.1f, 38.2f, 38.2f)
                curveToRelative(0f, 6.4f, -1.6f, 12.7f, -4.7f, 18.3f)
                lineTo(352f, 384f)
                lineTo(408.2f, 454.3f)
                curveToRelative(5f, 6.3f, 7.8f, 14.1f, 7.8f, 22.2f)
                curveToRelative(0f, 19.6f, -15.9f, 35.5f, -35.5f, 35.5f)
                lineTo(67.5f, 512f)
                curveToRelative(-19.6f, 0f, -35.5f, -15.9f, -35.5f, -35.5f)
                curveToRelative(0f, -8.1f, 2.7f, -15.9f, 7.8f, -22.2f)
                lineTo(96f, 384f)
                lineTo(4.7f, 216.6f)
                curveTo(1.6f, 210.9f, 0f, 204.6f, 0f, 198.2f)
                curveTo(0f, 177.1f, 17.1f, 160f, 38.2f, 160f)
                lineToRelative(153.8f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                close()
            }
        }.build()
        return _ChessKing!!
    }

@Suppress("ObjectPropertyName")
private var _ChessKing: ImageVector? = null
