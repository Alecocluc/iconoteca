package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.AustralSign: ImageVector
    get() {
        if (_AustralSign != null) {
            return _AustralSign!!
        }
        _AustralSign = ImageVector.Builder(
            name = "AustralSign",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(266.5f, 240f)
                lineToRelative(-85f, 0f)
                lineToRelative(42.5f, -106.4f)
                lineToRelative(42.5f, 106.4f)
                close()
                moveToRelative(68.9f, 0f)
                lineTo(262.9f, 58.3f)
                curveTo(256.5f, 42.4f, 241.1f, 32f, 224f, 32f)
                reflectiveCurveToRelative(-32.5f, 10.4f, -38.9f, 26.3f)
                lineTo(112.6f, 240f)
                lineTo(32f, 240f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(61.4f, 0f)
                lineToRelative(-19.2f, 48f)
                lineToRelative(-42.3f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(23.1f, 0f)
                lineToRelative(-20.8f, 52.1f)
                curveToRelative(-6.6f, 16.4f, 1.4f, 35f, 17.9f, 41.6f)
                reflectiveCurveToRelative(35f, -1.4f, 41.6f, -17.9f)
                lineToRelative(30.3f, -75.9f)
                lineToRelative(200f, 0f)
                lineToRelative(30.3f, 75.9f)
                curveToRelative(6.6f, 16.4f, 25.2f, 24.4f, 41.6f, 17.9f)
                reflectiveCurveToRelative(24.4f, -25.2f, 17.9f, -41.6f)
                lineTo(392.9f, 384f)
                lineTo(416f, 384f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-42.3f, 0f)
                lineToRelative(-19.2f, -48f)
                lineToRelative(61.4f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-80.6f, 0f)
                close()
                moveToRelative(-49.7f, 48f)
                lineToRelative(19.2f, 48f)
                lineToRelative(-161.6f, 0f)
                lineToRelative(19.2f, -48f)
                lineToRelative(123.3f, 0f)
                close()
            }
        }.build()
        return _AustralSign!!
    }

@Suppress("ObjectPropertyName")
private var _AustralSign: ImageVector? = null
