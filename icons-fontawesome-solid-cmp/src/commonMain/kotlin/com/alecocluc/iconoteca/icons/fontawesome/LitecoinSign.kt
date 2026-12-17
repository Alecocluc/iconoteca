package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.LitecoinSign: ImageVector
    get() {
        if (_LitecoinSign != null) {
            return _LitecoinSign!!
        }
        _LitecoinSign = ImageVector.Builder(
            name = "LitecoinSign",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 64f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveTo(64f, 46.3f, 64f, 64f)
                lineToRelative(0f, 157.9f)
                lineToRelative(-38.6f, 11f)
                curveToRelative(-12.7f, 3.6f, -20.1f, 16.9f, -16.5f, 29.7f)
                reflectiveCurveToRelative(16.9f, 20.1f, 29.7f, 16.5f)
                lineTo(64f, 271.8f)
                lineTo(64f, 448f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(256f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-224f, 0f)
                lineToRelative(0f, -162.5f)
                lineToRelative(134.6f, -38.5f)
                curveToRelative(12.7f, -3.6f, 20.1f, -16.9f, 16.5f, -29.7f)
                reflectiveCurveToRelative(-16.9f, -20.1f, -29.7f, -16.5f)
                lineTo(128f, 203.6f)
                lineTo(128f, 64f)
                close()
            }
        }.build()
        return _LitecoinSign!!
    }

@Suppress("ObjectPropertyName")
private var _LitecoinSign: ImageVector? = null
