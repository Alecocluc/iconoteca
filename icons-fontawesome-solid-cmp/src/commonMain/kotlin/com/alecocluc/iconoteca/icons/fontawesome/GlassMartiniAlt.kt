package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.GlassMartiniAlt: ImageVector
    get() {
        if (_GlassMartiniAlt != null) {
            return _GlassMartiniAlt!!
        }
        _GlassMartiniAlt = ImageVector.Builder(
            name = "GlassMartiniAlt",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.4f, 51.8f)
                curveTo(7.4f, 39.8f, 19.1f, 32f, 32f, 32f)
                lineToRelative(448f, 0f)
                curveToRelative(12.9f, 0f, 24.6f, 7.8f, 29.6f, 19.8f)
                reflectiveCurveToRelative(2.2f, 25.7f, -6.9f, 34.9f)
                lineTo(288f, 301.3f)
                lineTo(288f, 448f)
                lineTo(352f, 448f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-192f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -146.7f)
                lineToRelative(-214.6f, -214.6f)
                curveTo(0.2f, 77.5f, -2.5f, 63.7f, 2.4f, 51.8f)
                close()
                moveTo(354.7f, 144f)
                lineToRelative(48f, -48f)
                lineToRelative(-293.5f, 0f)
                lineToRelative(48f, 48f)
                lineToRelative(197.5f, 0f)
                close()
            }
        }.build()
        return _GlassMartiniAlt!!
    }

@Suppress("ObjectPropertyName")
private var _GlassMartiniAlt: ImageVector? = null
