package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MartiniGlassCitrus: ImageVector
    get() {
        if (_MartiniGlassCitrus != null) {
            return _MartiniGlassCitrus!!
        }
        _MartiniGlassCitrus = ImageVector.Builder(
            name = "MartiniGlassCitrus",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(576f, 80f)
                curveToRelative(0f, -44.2f, -35.8f, -80f, -80f, -80f)
                curveToRelative(-18f, 0f, -34.6f, 6f, -48f, 16f)
                lineToRelative(-81f, 0f)
                curveToRelative(23.6f, -47.4f, 72.5f, -80f, 129f, -80f)
                curveToRelative(79.5f, 0f, 144f, 64.5f, 144f, 144f)
                reflectiveCurveTo(575.5f, 224f, 496f, 224f)
                curveToRelative(-6.5f, 0f, -13f, -0.4f, -19.3f, -1.3f)
                lineToRelative(64f, -74.7f)
                curveToRelative(1.1f, -1.3f, 2.2f, -2.7f, 3.3f, -4.1f)
                curveToRelative(19.4f, -14.6f, 32f, -37.8f, 32f, -64f)
                close()
                moveTo(66.9f, 82.6f)
                curveTo(72.2f, 71.3f, 83.5f, 64f, 96f, 64f)
                lineToRelative(384f, 0f)
                curveToRelative(12.5f, 0f, 23.8f, 7.3f, 29.1f, 18.6f)
                reflectiveCurveToRelative(3.4f, 24.7f, -4.8f, 34.2f)
                lineToRelative(-184.3f, 215f)
                lineToRelative(0f, 116.2f)
                lineToRelative(64f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-192f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -116.2f)
                lineToRelative(-184.3f, -215f)
                curveToRelative(-8.1f, -9.5f, -10f, -22.8f, -4.8f, -34.2f)
                close()
                moveTo(165.6f, 128f)
                lineTo(288f, 270.8f)
                lineTo(410.4f, 128f)
                lineTo(165.6f, 128f)
                close()
            }
        }.build()
        return _MartiniGlassCitrus!!
    }

@Suppress("ObjectPropertyName")
private var _MartiniGlassCitrus: ImageVector? = null
