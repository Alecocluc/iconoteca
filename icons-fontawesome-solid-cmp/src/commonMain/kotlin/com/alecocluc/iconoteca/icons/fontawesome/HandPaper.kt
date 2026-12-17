package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HandPaper: ImageVector
    get() {
        if (_HandPaper != null) {
            return _HandPaper!!
        }
        _HandPaper = ImageVector.Builder(
            name = "HandPaper",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, 32f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 208f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                reflectiveCurveToRelative(-16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -176f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 272f)
                curveToRelative(0f, 1.5f, 0f, 3.1f, 0.1f, 4.6f)
                lineTo(67.6f, 283f)
                curveToRelative(-16f, -15.2f, -41.3f, -14.6f, -56.6f, 1.4f)
                reflectiveCurveTo(-3.6f, 325.7f, 12.4f, 341f)
                lineTo(124.8f, 448f)
                curveToRelative(43.1f, 41.1f, 100.4f, 64f, 160f, 64f)
                lineToRelative(19.2f, 0f)
                curveToRelative(97.2f, 0f, 176f, -78.8f, 176f, -176f)
                lineToRelative(0f, -208f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                reflectiveCurveToRelative(-16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -176f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 176f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                reflectiveCurveToRelative(-16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -208f)
                close()
            }
        }.build()
        return _HandPaper!!
    }

@Suppress("ObjectPropertyName")
private var _HandPaper: ImageVector? = null
