package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.DollyFlatbed: ImageVector
    get() {
        if (_DollyFlatbed != null) {
            return _DollyFlatbed!!
        }
        _DollyFlatbed = ImageVector.Builder(
            name = "DollyFlatbed",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 0f)
                curveTo(14.3f, 0f, 0f, 14.3f, 0f, 32f)
                reflectiveCurveTo(14.3f, 64f, 32f, 64f)
                lineToRelative(16f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 288f)
                curveToRelative(0f, 39.8f, 29.1f, 72.8f, 67.1f, 79f)
                curveToRelative(-2f, 5.3f, -3.1f, 11f, -3.1f, 17f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                reflectiveCurveToRelative(48f, -21.5f, 48f, -48f)
                curveToRelative(0f, -5.6f, -1f, -11f, -2.7f, -16f)
                lineToRelative(197.5f, 0f)
                curveToRelative(-1.8f, 5f, -2.7f, 10.4f, -2.7f, 16f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                reflectiveCurveToRelative(48f, -21.5f, 48f, -48f)
                curveToRelative(0f, -5.6f, -1f, -11f, -2.7f, -16f)
                lineToRelative(34.7f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-400f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -288f)
                curveTo(128f, 35.8f, 92.2f, 0f, 48f, 0f)
                lineTo(32f, 0f)
                close()
                moveTo(224f, 64f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 176f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(240f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -176f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineTo(224f, 64f)
                close()
            }
        }.build()
        return _DollyFlatbed!!
    }

@Suppress("ObjectPropertyName")
private var _DollyFlatbed: ImageVector? = null
