package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BrazilianRealSign: ImageVector
    get() {
        if (_BrazilianRealSign != null) {
            return _BrazilianRealSign!!
        }
        _BrazilianRealSign = ImageVector.Builder(
            name = "BrazilianRealSign",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(400f, 16f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 16f)
                lineToRelative(16f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-48.9f, 0f)
                curveToRelative(-26f, 0f, -47.1f, 21.1f, -47.1f, 47.1f)
                curveToRelative(0f, 22.5f, 15.9f, 41.8f, 37.9f, 46.2f)
                lineToRelative(32.8f, 6.6f)
                curveToRelative(51.9f, 10.4f, 89.3f, 56f, 89.3f, 109f)
                curveToRelative(0f, 50.6f, -33.8f, 93.3f, -80f, 106.7f)
                lineToRelative(0f, 20.4f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -16f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(64.9f, 0f)
                curveToRelative(26f, 0f, 47.1f, -21.1f, 47.1f, -47.1f)
                curveToRelative(0f, -22.5f, -15.9f, -41.8f, -37.9f, -46.2f)
                lineToRelative(-32.8f, -6.6f)
                curveToRelative(-51.9f, -10.4f, -89.3f, -56f, -89.3f, -109f)
                curveToRelative(0f, -50.6f, 33.8f, -93.2f, 80f, -106.7f)
                lineTo(368f, 48f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                close()
                moveTo(0f, 64f)
                curveTo(0f, 46.3f, 14.3f, 32f, 32f, 32f)
                lineToRelative(80f, 0f)
                curveToRelative(79.5f, 0f, 144f, 64.5f, 144f, 144f)
                curveToRelative(0f, 54.3f, -30f, 101.5f, -74.4f, 126.1f)
                lineToRelative(41f, 136.7f)
                curveToRelative(5.1f, 16.9f, -4.5f, 34.8f, -21.5f, 39.8f)
                reflectiveCurveToRelative(-34.8f, -4.5f, -39.8f, -21.5f)
                lineTo(120.1f, 319.8f)
                curveToRelative(-2.7f, 0.1f, -5.4f, 0.2f, -8.1f, 0.2f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveTo(0f, 465.7f, 0f, 448f)
                lineTo(0f, 64f)
                close()
                moveTo(64f, 256f)
                lineToRelative(48f, 0f)
                curveToRelative(44.2f, 0f, 80f, -35.8f, 80f, -80f)
                reflectiveCurveToRelative(-35.8f, -80f, -80f, -80f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, 160f)
                close()
            }
        }.build()
        return _BrazilianRealSign!!
    }

@Suppress("ObjectPropertyName")
private var _BrazilianRealSign: ImageVector? = null
