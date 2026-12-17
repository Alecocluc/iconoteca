package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.SquareBluesky: ImageVector
    get() {
        if (_SquareBluesky != null) {
            return _SquareBluesky!!
        }
        _SquareBluesky = ImageVector.Builder(
            name = "SquareBluesky",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                close()
                moveTo(224f, 247.4f)
                curveToRelative(14.5f, -30f, 54f, -85.8f, 90.7f, -113.3f)
                curveToRelative(26.5f, -19.9f, 69.3f, -35.2f, 69.3f, 13.7f)
                curveToRelative(0f, 9.8f, -5.6f, 82.1f, -8.9f, 93.8f)
                curveToRelative(-11.4f, 40.8f, -53f, 51.2f, -90f, 44.9f)
                curveToRelative(64.7f, 11f, 81.2f, 47.5f, 45.6f, 84f)
                curveToRelative(-67.5f, 69.3f, -97f, -17.4f, -104.6f, -39.6f)
                lineToRelative(-0.3f, -0.9f)
                curveToRelative(-0.9f, -2.6f, -1.4f, -4.1f, -1.8f, -4.1f)
                reflectiveCurveToRelative(-0.9f, 1.5f, -1.8f, 4.1f)
                curveToRelative(-0.1f, 0.3f, -0.2f, 0.6f, -0.3f, 0.9f)
                curveToRelative(-7.6f, 22.2f, -37.1f, 108.8f, -104.6f, 39.6f)
                curveToRelative(-35.5f, -36.5f, -19.1f, -73f, 45.6f, -84f)
                curveToRelative(-37f, 6.3f, -78.6f, -4.1f, -90f, -44.9f)
                curveToRelative(-3.3f, -11.7f, -8.9f, -84f, -8.9f, -93.8f)
                curveToRelative(0f, -48.9f, 42.9f, -33.5f, 69.3f, -13.7f)
                curveToRelative(36.7f, 27.5f, 76.2f, 83.4f, 90.7f, 113.3f)
                close()
            }
        }.build()
        return _SquareBluesky!!
    }

@Suppress("ObjectPropertyName")
private var _SquareBluesky: ImageVector? = null
