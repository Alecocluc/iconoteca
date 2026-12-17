package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.RupeeSign: ImageVector
    get() {
        if (_RupeeSign != null) {
            return _RupeeSign!!
        }
        _RupeeSign = ImageVector.Builder(
            name = "RupeeSign",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveToRelative(285.1f, -32f)
                lineToRelative(34.9f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-34.9f, 0f)
                curveToRelative(-7.2f, 0f, -13.1f, 5.9f, -13.1f, 13.1f)
                curveToRelative(0f, 5.7f, 3.7f, 10.7f, 9.1f, 12.5f)
                lineToRelative(49.4f, 15.9f)
                curveToRelative(31.9f, 10.3f, 53.5f, 39.9f, 53.5f, 73.4f)
                curveToRelative(0f, 42.6f, -34.5f, 77.1f, -77.1f, 77.1f)
                lineTo(320f, 480f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(50.9f, 0f)
                curveToRelative(7.2f, 0f, 13.1f, -5.9f, 13.1f, -13.1f)
                curveToRelative(0f, -5.7f, -3.7f, -10.7f, -9.1f, -12.5f)
                lineToRelative(-49.4f, -15.9f)
                curveToRelative(-31.9f, -10.3f, -53.5f, -39.9f, -53.5f, -73.4f)
                curveToRelative(0f, -42.6f, 34.5f, -77.1f, 77.1f, -77.1f)
                close()
            }
        }.build()
        return _RupeeSign!!
    }

@Suppress("ObjectPropertyName")
private var _RupeeSign: ImageVector? = null
