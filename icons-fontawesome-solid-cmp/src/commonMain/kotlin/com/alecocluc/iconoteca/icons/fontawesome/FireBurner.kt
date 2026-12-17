package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FireBurner: ImageVector
    get() {
        if (_FireBurner != null) {
            return _FireBurner!!
        }
        _FireBurner = ImageVector.Builder(
            name = "FireBurner",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(281.7f, 48.3f)
                lineTo(294f, 34.5f)
                curveToRelative(5.4f, -6.1f, 13.3f, -8.8f, 20.9f, -8.9f)
                curveToRelative(7.2f, 0f, 14.3f, 2.6f, 19.9f, 7.8f)
                curveToRelative(19.7f, 18.3f, 39.8f, 43.2f, 55f, 70.6f)
                curveToRelative(15.1f, 27.2f, 26.2f, 58.1f, 26.2f, 88.1f)
                curveToRelative(0f, 88.7f, -71.3f, 159.8f, -160f, 159.8f)
                curveToRelative(-89.6f, 0f, -160f, -71.3f, -160f, -159.8f)
                curveToRelative(0f, -37.3f, 16f, -73.4f, 36.8f, -104.5f)
                curveToRelative(20.9f, -31.3f, 47.5f, -59f, 70.9f, -80.2f)
                curveToRelative(5.7f, -5.2f, 13.1f, -7.7f, 20.3f, -7.5f)
                reflectiveCurveToRelative(13.4f, 3.2f, 18.8f, 7.5f)
                curveToRelative(14.4f, 11.4f, 38.9f, 40.7f, 38.9f, 40.7f)
                close()
                moveTo(320f, 240.2f)
                curveToRelative(0f, -36.5f, -37f, -73f, -54.8f, -88.4f)
                curveToRelative(-5.4f, -4.7f, -13.1f, -4.7f, -18.5f, 0f)
                curveToRelative(-17.7f, 15.4f, -54.8f, 51.9f, -54.8f, 88.4f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                reflectiveCurveToRelative(64f, -28.7f, 64f, -64f)
                close()
                moveTo(92.8f, 320f)
                curveToRelative(37.7f, 48.3f, 96.1f, 80f, 163.2f, 80f)
                curveToRelative(66.5f, 0f, 125.1f, -31.7f, 163f, -80f)
                lineToRelative(45f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineTo(48f, 480f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                lineToRelative(44.8f, 0f)
                close()
                moveTo(456f, 400f)
                arcToRelative(24f, 24f, 0f, true, false, -48f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, 48f, 0f)
                close()
            }
        }.build()
        return _FireBurner!!
    }

@Suppress("ObjectPropertyName")
private var _FireBurner: ImageVector? = null
