package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PuzzlePiece: ImageVector
    get() {
        if (_PuzzlePiece != null) {
            return _PuzzlePiece!!
        }
        _PuzzlePiece = ImageVector.Builder(
            name = "PuzzlePiece",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 0f)
                curveToRelative(35.3f, 0f, 64f, 21.5f, 64f, 48f)
                curveToRelative(0f, 10.4f, -4.4f, 20f, -12f, 27.9f)
                curveToRelative(-6.6f, 6.9f, -12f, 15.3f, -12f, 24.9f)
                curveToRelative(0f, 15f, 12.2f, 27.2f, 27.2f, 27.2f)
                lineToRelative(44.8f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 44.8f)
                curveToRelative(0f, 15f, 12.2f, 27.2f, 27.2f, 27.2f)
                curveToRelative(9.5f, 0f, 18f, -5.4f, 24.9f, -12f)
                curveToRelative(7.9f, -7.5f, 17.5f, -12f, 27.9f, -12f)
                curveToRelative(26.5f, 0f, 48f, 28.7f, 48f, 64f)
                reflectiveCurveToRelative(-21.5f, 64f, -48f, 64f)
                curveToRelative(-10.4f, 0f, -20.1f, -4.4f, -27.9f, -12f)
                curveToRelative(-6.9f, -6.6f, -15.3f, -12f, -24.9f, -12f)
                curveToRelative(-15f, 0f, -27.2f, 12.2f, -27.2f, 27.2f)
                lineTo(384f, 464f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-56.8f, 0f)
                curveToRelative(-12.8f, 0f, -23.2f, -10.4f, -23.2f, -23.2f)
                curveToRelative(0f, -9.2f, 5.8f, -17.3f, 13.2f, -22.8f)
                curveToRelative(11.6f, -8.7f, 18.8f, -20.7f, 18.8f, -34f)
                curveToRelative(0f, -26.5f, -28.7f, -48f, -64f, -48f)
                reflectiveCurveToRelative(-64f, 21.5f, -64f, 48f)
                curveToRelative(0f, 13.3f, 7.2f, 25.3f, 18.8f, 34f)
                curveToRelative(7.4f, 5.5f, 13.2f, 13.5f, 13.2f, 22.8f)
                curveToRelative(0f, 12.8f, -10.4f, 23.2f, -23.2f, 23.2f)
                lineTo(48f, 512f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineTo(0f, 343.2f)
                curveToRelative(0f, -12.8f, 10.4f, -23.2f, 23.2f, -23.2f)
                curveToRelative(9.2f, 0f, 17.3f, 5.8f, 22.8f, 13.2f)
                curveToRelative(8.7f, 11.6f, 20.7f, 18.8f, 34f, 18.8f)
                curveToRelative(26.5f, 0f, 48f, -28.7f, 48f, -64f)
                reflectiveCurveToRelative(-21.5f, -64f, -48f, -64f)
                curveToRelative(-13.3f, 0f, -25.3f, 7.2f, -34f, 18.8f)
                curveToRelative(-5.5f, 7.4f, -13.5f, 13.2f, -22.8f, 13.2f)
                curveToRelative(-12.8f, 0f, -23.2f, -10.4f, -23.2f, -23.2f)
                lineTo(0f, 176f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                lineToRelative(108.8f, 0f)
                curveToRelative(15f, 0f, 27.2f, -12.2f, 27.2f, -27.2f)
                curveToRelative(0f, -9.5f, -5.4f, -18f, -12f, -24.9f)
                curveToRelative(-7.5f, -7.9f, -12f, -17.5f, -12f, -27.9f)
                curveToRelative(0f, -26.5f, 28.7f, -48f, 64f, -48f)
                close()
            }
        }.build()
        return _PuzzlePiece!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzlePiece: ImageVector? = null
