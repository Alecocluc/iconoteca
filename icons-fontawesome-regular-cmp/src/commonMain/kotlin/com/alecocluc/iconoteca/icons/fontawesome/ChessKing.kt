package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.ChessKing: ImageVector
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
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 40f)
                lineToRelative(48f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, 80f)
                lineToRelative(161.8f, 0f)
                curveToRelative(21.1f, 0f, 38.2f, 17.1f, 38.2f, 38.2f)
                curveToRelative(0f, 6.4f, -1.6f, 12.7f, -4.7f, 18.3f)
                lineTo(357.2f, 374.5f)
                lineTo(405.6f, 435f)
                curveToRelative(6.7f, 8.4f, 10.4f, 18.8f, 10.4f, 29.6f)
                curveToRelative(0f, 26.2f, -21.2f, 47.4f, -47.4f, 47.4f)
                lineTo(79.4f, 512f)
                curveToRelative(-26.2f, 0f, -47.4f, -21.2f, -47.4f, -47.4f)
                curveToRelative(0f, -10.8f, 3.7f, -21.2f, 10.4f, -29.6f)
                lineTo(90.8f, 374.5f)
                lineTo(4.7f, 216.6f)
                curveTo(1.6f, 210.9f, 0f, 204.6f, 0f, 198.2f)
                curveTo(0f, 177.1f, 17.1f, 160f, 38.2f, 160f)
                lineToRelative(161.8f, 0f)
                lineToRelative(0f, -80f)
                lineToRelative(-48f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                lineToRelative(48f, 0f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                close()
                moveTo(131.8f, 400f)
                lineToRelative(-3.6f, 4.4f)
                lineToRelative(-47.6f, 59.6f)
                lineToRelative(286.6f, 0f)
                lineToRelative(-47.6f, -59.6f)
                lineToRelative(-3.6f, -4.4f)
                lineToRelative(-184.3f, 0f)
                close()
                moveToRelative(1.1f, -48.5f)
                lineToRelative(0.3f, 0.5f)
                lineToRelative(181.6f, 0f)
                lineToRelative(0.3f, -0.5f)
                lineToRelative(78.3f, -143.5f)
                lineToRelative(-338.7f, 0f)
                lineToRelative(78.3f, 143.5f)
                close()
            }
        }.build()
        return _ChessKing!!
    }

@Suppress("ObjectPropertyName")
private var _ChessKing: ImageVector? = null
