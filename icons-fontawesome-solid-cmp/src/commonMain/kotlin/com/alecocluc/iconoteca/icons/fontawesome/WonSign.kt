package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.WonSign: ImageVector
    get() {
        if (_WonSign != null) {
            return _WonSign!!
        }
        _WonSign = ImageVector.Builder(
            name = "WonSign",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(62.4f, 53.9f)
                curveTo(56.8f, 37.1f, 38.7f, 28.1f, 21.9f, 33.6f)
                reflectiveCurveTo(-3.9f, 57.4f, 1.7f, 74.1f)
                lineTo(56.9f, 240f)
                lineTo(32f, 240f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(40.9f, 0f)
                lineToRelative(56.7f, 170.1f)
                curveToRelative(4.5f, 13.5f, 17.4f, 22.4f, 31.6f, 21.9f)
                reflectiveCurveToRelative(26.4f, -10.4f, 29.8f, -24.2f)
                lineTo(233f, 288f)
                lineTo(279f, 288f)
                lineTo(321f, 455.8f)
                curveToRelative(3.4f, 13.8f, 15.6f, 23.7f, 29.8f, 24.2f)
                reflectiveCurveToRelative(27.1f, -8.4f, 31.6f, -21.9f)
                lineTo(439.1f, 288f)
                lineTo(480f, 288f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-24.9f, 0f)
                lineToRelative(55.3f, -165.9f)
                curveToRelative(5.6f, -16.8f, -3.5f, -34.9f, -20.2f, -40.5f)
                reflectiveCurveToRelative(-34.9f, 3.5f, -40.5f, 20.2f)
                lineToRelative(-62f, 186.1f)
                lineToRelative(-54.6f, 0f)
                lineToRelative(-45.9f, -183.8f)
                curveTo(283.5f, 42f, 270.7f, 32f, 256f, 32f)
                reflectiveCurveToRelative(-27.5f, 10f, -31f, 24.2f)
                lineTo(179f, 240f)
                lineTo(124.4f, 240f)
                lineTo(62.4f, 53.9f)
                close()
                moveToRelative(78f, 234.1f)
                lineToRelative(26.6f, 0f)
                lineToRelative(-11.4f, 45.6f)
                lineToRelative(-15.2f, -45.6f)
                close()
                moveTo(245f, 240f)
                lineToRelative(11f, -44.1f)
                lineToRelative(11f, 44.1f)
                lineToRelative(-22f, 0f)
                close()
                moveToRelative(100f, 48f)
                lineToRelative(26.6f, 0f)
                lineToRelative(-15.2f, 45.6f)
                lineToRelative(-11.4f, -45.6f)
                close()
            }
        }.build()
        return _WonSign!!
    }

@Suppress("ObjectPropertyName")
private var _WonSign: ImageVector? = null
