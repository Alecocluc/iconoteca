package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.FontAwesomeLogoFull: ImageVector
    get() {
        if (_FontAwesomeLogoFull != null) {
            return _FontAwesomeLogoFull!!
        }
        _FontAwesomeLogoFull = ImageVector.Builder(
            name = "FontAwesomeLogoFull",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(91.7f, 96f)
                curveTo(106.3f, 86.8f, 116f, 70.5f, 116f, 52f)
                curveTo(116f, 23.3f, 92.7f, 0f, 64f, 0f)
                reflectiveCurveTo(12f, 23.3f, 12f, 52f)
                curveToRelative(0f, 16.7f, 7.8f, 31.5f, 20f, 41f)
                lineToRelative(0f, 419f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(373.6f, 0f)
                curveToRelative(14.6f, 0f, 26.4f, -11.8f, 26.4f, -26.4f)
                curveToRelative(0f, -3.7f, -0.8f, -7.3f, -2.3f, -10.7f)
                lineTo(432f, 272f)
                lineTo(493.7f, 133.1f)
                curveToRelative(1.5f, -3.4f, 2.3f, -7f, 2.3f, -10.7f)
                curveToRelative(0f, -14.6f, -11.8f, -26.4f, -26.4f, -26.4f)
                lineTo(91.7f, 96f)
                close()
            }
        }.build()
        return _FontAwesomeLogoFull!!
    }

@Suppress("ObjectPropertyName")
private var _FontAwesomeLogoFull: ImageVector? = null
