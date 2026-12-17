package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ExclamationTriangle: ImageVector
    get() {
        if (_ExclamationTriangle != null) {
            return _ExclamationTriangle!!
        }
        _ExclamationTriangle = ImageVector.Builder(
            name = "ExclamationTriangle",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 0f)
                curveToRelative(14.7f, 0f, 28.2f, 8.1f, 35.2f, 21f)
                lineToRelative(216f, 400f)
                curveToRelative(6.7f, 12.4f, 6.4f, 27.4f, -0.8f, 39.5f)
                reflectiveCurveTo(486.1f, 480f, 472f, 480f)
                lineTo(40f, 480f)
                curveToRelative(-14.1f, 0f, -27.2f, -7.4f, -34.4f, -19.5f)
                reflectiveCurveToRelative(-7.5f, -27.1f, -0.8f, -39.5f)
                lineToRelative(216f, -400f)
                curveToRelative(7f, -12.9f, 20.5f, -21f, 35.2f, -21f)
                close()
                moveToRelative(0f, 352f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                close()
                moveToRelative(0f, -192f)
                curveToRelative(-18.2f, 0f, -32.7f, 15.5f, -31.4f, 33.7f)
                lineToRelative(7.4f, 104f)
                curveToRelative(0.9f, 12.5f, 11.4f, 22.3f, 23.9f, 22.3f)
                curveToRelative(12.6f, 0f, 23f, -9.7f, 23.9f, -22.3f)
                lineToRelative(7.4f, -104f)
                curveToRelative(1.3f, -18.2f, -13.1f, -33.7f, -31.4f, -33.7f)
                close()
            }
        }.build()
        return _ExclamationTriangle!!
    }

@Suppress("ObjectPropertyName")
private var _ExclamationTriangle: ImageVector? = null
