package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.SteamSquare: ImageVector
    get() {
        if (_SteamSquare != null) {
            return _SteamSquare!!
        }
        _SteamSquare = ImageVector.Builder(
            name = "SteamSquare",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(165.6f, 309.1f)
                curveToRelative(18.6f, 7.7f, 27.3f, 28.9f, 19.6f, 47.4f)
                reflectiveCurveToRelative(-29f, 27.2f, -47.6f, 19.4f)
                lineToRelative(-28.5f, -11.8f)
                curveToRelative(5f, 10.6f, 13.8f, 19.4f, 25.4f, 24.2f)
                curveToRelative(25.2f, 10.5f, 54.1f, -1.4f, 64.6f, -26.5f)
                curveToRelative(5.1f, -12.1f, 5.1f, -25.5f, 0.1f, -37.7f)
                curveToRelative(-5.1f, -12.1f, -14.5f, -21.6f, -26.7f, -26.7f)
                curveToRelative(-12.1f, -5f, -25f, -4.8f, -36.4f, -0.5f)
                lineToRelative(29.5f, 12.2f)
                close()
                moveTo(448f, 96f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineToRelative(0f, 144.7f)
                lineToRelative(116.6f, 48.1f)
                curveToRelative(12f, -8.2f, 26.2f, -12.1f, 40.7f, -11.3f)
                lineToRelative(55.4f, -80.2f)
                lineToRelative(0f, -1.1f)
                curveToRelative(0f, -48.2f, 39.3f, -87.5f, 87.6f, -87.5f)
                reflectiveCurveToRelative(87.6f, 39.3f, 87.6f, 87.5f)
                curveToRelative(0f, 49.2f, -40.9f, 88.7f, -89.6f, 87.5f)
                lineToRelative(-79f, 56.3f)
                curveToRelative(1.6f, 38.5f, -29.1f, 68.8f, -65.7f, 68.8f)
                curveToRelative(-31.8f, 0f, -58.5f, -22.7f, -64.5f, -52.7f)
                lineTo(0f, 319.2f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                close()
                moveTo(241.9f, 196.2f)
                arcToRelative(58.4f, 58.4f, 0f, true, false, 116.8f, 0f)
                arcToRelative(58.4f, 58.4f, 0f, true, false, -116.8f, 0f)
                close()
                moveToRelative(102.4f, -0.1f)
                arcToRelative(43.9f, 43.9f, 0f, true, true, -87.8f, 0f)
                arcToRelative(43.9f, 43.9f, 0f, true, true, 87.8f, 0f)
                close()
            }
        }.build()
        return _SteamSquare!!
    }

@Suppress("ObjectPropertyName")
private var _SteamSquare: ImageVector? = null
