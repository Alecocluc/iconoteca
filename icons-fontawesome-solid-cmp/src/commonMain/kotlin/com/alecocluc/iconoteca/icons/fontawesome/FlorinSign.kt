package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FlorinSign: ImageVector
    get() {
        if (_FlorinSign != null) {
            return _FlorinSign!!
        }
        _FlorinSign = ImageVector.Builder(
            name = "FlorinSign",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(314.7f, 32f)
                curveToRelative(-38.8f, 0f, -73.7f, 23.3f, -88.6f, 59.1f)
                lineTo(170.7f, 224f)
                lineTo(64f, 224f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(80f, 0f)
                lineToRelative(-45.1f, 108.3f)
                curveToRelative(-5f, 11.9f, -16.6f, 19.7f, -29.5f, 19.7f)
                lineTo(32f, 416f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(37.3f, 0f)
                curveToRelative(38.8f, 0f, 73.7f, -23.3f, 88.6f, -59.1f)
                lineTo(213.3f, 288f)
                lineTo(320f, 288f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-80f, 0f)
                lineToRelative(45.1f, -108.3f)
                curveToRelative(5f, -11.9f, 16.6f, -19.7f, 29.5f, -19.7f)
                lineTo(352f, 96f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-37.3f, 0f)
                close()
            }
        }.build()
        return _FlorinSign!!
    }

@Suppress("ObjectPropertyName")
private var _FlorinSign: ImageVector? = null
