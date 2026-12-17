package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Play: ImageVector
    get() {
        if (_Play != null) {
            return _Play!!
        }
        _Play = ImageVector.Builder(
            name = "Play",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(91.2f, 36.9f)
                curveToRelative(-12.4f, -6.8f, -27.4f, -6.5f, -39.6f, 0.7f)
                reflectiveCurveTo(32f, 57.9f, 32f, 72f)
                lineToRelative(0f, 368f)
                curveToRelative(0f, 14.1f, 7.5f, 27.2f, 19.6f, 34.4f)
                reflectiveCurveToRelative(27.2f, 7.5f, 39.6f, 0.7f)
                lineToRelative(336f, -184f)
                curveToRelative(12.8f, -7f, 20.8f, -20.5f, 20.8f, -35.1f)
                reflectiveCurveToRelative(-8f, -28.1f, -20.8f, -35.1f)
                lineToRelative(-336f, -184f)
                close()
            }
        }.build()
        return _Play!!
    }

@Suppress("ObjectPropertyName")
private var _Play: ImageVector? = null
