package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.RedditSquare: ImageVector
    get() {
        if (_RedditSquare != null) {
            return _RedditSquare!!
        }
        _RedditSquare = ImageVector.Builder(
            name = "RedditSquare",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 32f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 320f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 480f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 96f)
                curveTo(0f, 60.7f, 28.7f, 32f, 64f, 32f)
                close()
                moveTo(305.9f, 166.4f)
                curveToRelative(20.6f, 0f, 37.3f, -16.7f, 37.3f, -37.3f)
                reflectiveCurveToRelative(-16.7f, -37.3f, -37.3f, -37.3f)
                curveToRelative(-18f, 0f, -33.1f, 12.8f, -36.6f, 29.8f)
                curveToRelative(-30.2f, 3.2f, -53.8f, 28.8f, -53.8f, 59.9f)
                lineToRelative(0f, 0.2f)
                curveToRelative(-32.8f, 1.4f, -62.8f, 10.7f, -86.6f, 25.5f)
                curveToRelative(-8.8f, -6.8f, -19.9f, -10.9f, -32f, -10.9f)
                curveToRelative(-28.9f, 0f, -52.3f, 23.4f, -52.3f, 52.3f)
                curveToRelative(0f, 21f, 12.3f, 39f, 30.1f, 47.4f)
                curveToRelative(1.7f, 60.7f, 67.9f, 109.6f, 149.3f, 109.6f)
                reflectiveCurveToRelative(147.6f, -48.9f, 149.3f, -109.7f)
                curveToRelative(17.7f, -8.4f, 29.9f, -26.4f, 29.9f, -47.3f)
                curveToRelative(0f, -28.9f, -23.4f, -52.3f, -52.3f, -52.3f)
                curveToRelative(-12f, 0f, -23f, 4f, -31.9f, 10.8f)
                curveToRelative(-24f, -14.9f, -54.3f, -24.2f, -87.5f, -25.4f)
                lineToRelative(0f, -0.1f)
                curveToRelative(0f, -22.2f, 16.5f, -40.7f, 37.9f, -43.7f)
                curveToRelative(3.9f, 16.5f, 18.7f, 28.7f, 36.3f, 28.7f)
                lineToRelative(0.2f, -0.2f)
                close()
                moveTo(155f, 248.1f)
                curveToRelative(14.6f, 0f, 25.8f, 15.4f, 25f, 34.4f)
                reflectiveCurveToRelative(-11.8f, 25.9f, -26.5f, 25.9f)
                reflectiveCurveToRelative(-27.5f, -7.7f, -26.6f, -26.7f)
                reflectiveCurveToRelative(13.5f, -33.5f, 28.1f, -33.5f)
                lineToRelative(0f, -0.1f)
                close()
                moveToRelative(166.4f, 33.5f)
                curveToRelative(0.9f, 19f, -12f, 26.7f, -26.6f, 26.7f)
                reflectiveCurveToRelative(-25.6f, -6.9f, -26.5f, -25.9f)
                reflectiveCurveToRelative(10.3f, -34.4f, 25f, -34.4f)
                reflectiveCurveToRelative(27.3f, 14.6f, 28.1f, 33.5f)
                lineToRelative(0f, 0.1f)
                close()
                moveToRelative(-42.1f, 49.6f)
                curveToRelative(-9f, 21.5f, -30.3f, 36.7f, -55.1f, 36.7f)
                reflectiveCurveToRelative(-46.1f, -15.1f, -55.1f, -36.7f)
                curveToRelative(-1.1f, -2.6f, 0.7f, -5.4f, 3.4f, -5.7f)
                curveToRelative(16.1f, -1.6f, 33.5f, -2.5f, 51.7f, -2.5f)
                reflectiveCurveToRelative(35.6f, 0.9f, 51.7f, 2.5f)
                curveToRelative(2.7f, 0.3f, 4.5f, 3.1f, 3.4f, 5.7f)
                close()
            }
        }.build()
        return _RedditSquare!!
    }

@Suppress("ObjectPropertyName")
private var _RedditSquare: ImageVector? = null
