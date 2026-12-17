package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.WineGlassEmpty: ImageVector
    get() {
        if (_WineGlassEmpty != null) {
            return _WineGlassEmpty!!
        }
        _WineGlassEmpty = ImageVector.Builder(
            name = "WineGlassEmpty",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 0f)
                curveTo(48.7f, 0f, 35.6f, 10.8f, 32.6f, 25.7f)
                lineTo(3.2f, 173f)
                curveTo(1.1f, 183.5f, 0f, 194.2f, 0f, 205f)
                lineToRelative(0f, 3f)
                curveToRelative(0f, 77.4f, 55f, 142f, 128f, 156.8f)
                lineToRelative(0f, 115.2f)
                lineToRelative(-64f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(192f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -115.2f)
                curveTo(265f, 350f, 320f, 285.4f, 320f, 208f)
                lineToRelative(0f, -3f)
                curveToRelative(0f, -10.7f, -1.1f, -21.4f, -3.2f, -32f)
                lineTo(287.4f, 25.7f)
                curveTo(284.4f, 10.8f, 271.3f, 0f, 256f, 0f)
                lineTo(64f, 0f)
                close()
                moveToRelative(1.9f, 185.6f)
                lineTo(90.2f, 64f)
                lineTo(229.8f, 64f)
                lineTo(254.1f, 185.6f)
                curveToRelative(1.3f, 6.4f, 1.9f, 12.9f, 1.9f, 19.4f)
                lineToRelative(0f, 3f)
                curveToRelative(0f, 53f, -43f, 96f, -96f, 96f)
                reflectiveCurveToRelative(-96f, -43f, -96f, -96f)
                lineToRelative(0f, -3f)
                curveToRelative(0f, -6.5f, 0.6f, -13f, 1.9f, -19.4f)
                close()
            }
        }.build()
        return _WineGlassEmpty!!
    }

@Suppress("ObjectPropertyName")
private var _WineGlassEmpty: ImageVector? = null
