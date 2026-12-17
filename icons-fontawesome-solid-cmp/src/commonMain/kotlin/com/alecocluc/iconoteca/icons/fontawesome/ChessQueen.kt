package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ChessQueen: ImageVector
    get() {
        if (_ChessQueen != null) {
            return _ChessQueen!!
        }
        _ChessQueen = ImageVector.Builder(
            name = "ChessQueen",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 80f)
                arcToRelative(48f, 48f, 0f, true, false, 0f, -96f)
                arcToRelative(48f, 48f, 0f, true, false, 0f, 96f)
                close()
                moveTo(5.5f, 185f)
                lineTo(128f, 384f)
                lineTo(71.8f, 454.3f)
                curveToRelative(-5f, 6.3f, -7.8f, 14.1f, -7.8f, 22.2f)
                curveToRelative(0f, 19.6f, 15.9f, 35.5f, 35.5f, 35.5f)
                lineToRelative(312.9f, 0f)
                curveToRelative(19.6f, 0f, 35.5f, -15.9f, 35.5f, -35.5f)
                curveToRelative(0f, -8.1f, -2.7f, -15.9f, -7.8f, -22.2f)
                lineTo(384f, 384f)
                lineTo(506.5f, 185f)
                curveToRelative(3.6f, -5.9f, 5.5f, -12.7f, 5.5f, -19.6f)
                lineToRelative(0f, -0.6f)
                curveToRelative(0f, -20.3f, -16.5f, -36.8f, -36.8f, -36.8f)
                curveToRelative(-7.3f, 0f, -14.4f, 2.2f, -20.4f, 6.2f)
                lineToRelative(-16.9f, 11.3f)
                curveToRelative(-12.7f, 8.5f, -29.6f, 6.8f, -40.4f, -4f)
                lineToRelative(-34.1f, -34.1f)
                curveTo(356.1f, 100.1f, 346.2f, 96f, 336f, 96f)
                reflectiveCurveToRelative(-20.1f, 4.1f, -27.3f, 11.3f)
                lineToRelative(-30.1f, 30.1f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                lineToRelative(-30.1f, -30.1f)
                curveTo(196.1f, 100.1f, 186.2f, 96f, 176f, 96f)
                reflectiveCurveToRelative(-20.1f, 4.1f, -27.3f, 11.3f)
                lineToRelative(-34.1f, 34.1f)
                curveToRelative(-10.8f, 10.8f, -27.7f, 12.5f, -40.4f, 4f)
                lineTo(57.3f, 134.2f)
                curveToRelative(-6.1f, -4f, -13.2f, -6.2f, -20.4f, -6.2f)
                curveToRelative(-20.3f, 0f, -36.8f, 16.5f, -36.8f, 36.8f)
                lineToRelative(0f, 0.6f)
                curveToRelative(0f, 6.9f, 1.9f, 13.7f, 5.5f, 19.6f)
                close()
            }
        }.build()
        return _ChessQueen!!
    }

@Suppress("ObjectPropertyName")
private var _ChessQueen: ImageVector? = null
