package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FastForward: ImageVector
    get() {
        if (_FastForward != null) {
            return _FastForward!!
        }
        _FastForward = ImageVector.Builder(
            name = "FastForward",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.8f, 477.6f)
                curveToRelative(12f, 5f, 25.7f, 2.2f, 34.9f, -6.9f)
                lineTo(224f, 301.3f)
                lineTo(224f, 448f)
                curveToRelative(0f, 12.9f, 7.8f, 24.6f, 19.8f, 29.6f)
                reflectiveCurveToRelative(25.7f, 2.2f, 34.9f, -6.9f)
                lineTo(448f, 301.3f)
                lineTo(448f, 448f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -384f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 146.7f)
                lineToRelative(-169.4f, -169.4f)
                curveToRelative(-9.2f, -9.2f, -22.9f, -11.9f, -34.9f, -6.9f)
                reflectiveCurveTo(224f, 51.1f, 224f, 64f)
                lineTo(224f, 210.7f)
                lineTo(54.6f, 41.4f)
                curveToRelative(-9.2f, -9.2f, -22.9f, -11.9f, -34.9f, -6.9f)
                reflectiveCurveTo(0f, 51.1f, 0f, 64f)
                lineTo(0f, 448f)
                curveToRelative(0f, 12.9f, 7.8f, 24.6f, 19.8f, 29.6f)
                close()
            }
        }.build()
        return _FastForward!!
    }

@Suppress("ObjectPropertyName")
private var _FastForward: ImageVector? = null
