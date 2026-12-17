package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Crop: ImageVector
    get() {
        if (_Crop != null) {
            return _Crop!!
        }
        _Crop = ImageVector.Builder(
            name = "Crop",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 109.3f)
                lineToRelative(54.6f, -54.6f)
                curveToRelative(12.5f, -12.5f, 12.5f, -32.8f, 0f, -45.3f)
                reflectiveCurveToRelative(-32.8f, -12.5f, -45.3f, 0f)
                lineTo(402.7f, 64f)
                lineTo(176f, 64f)
                lineTo(176f, 128f)
                lineTo(338.7f, 128f)
                lineTo(128f, 338.7f)
                lineTo(128f, 32f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveTo(64f, 14.3f, 64f, 32f)
                lineToRelative(0f, 32f)
                lineToRelative(-32f, 0f)
                curveTo(14.3f, 64f, 0f, 78.3f, 0f, 96f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(208f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(-162.7f, 0f)
                lineToRelative(210.7f, -210.7f)
                lineToRelative(0f, 306.7f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -32f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, -274.7f)
                close()
            }
        }.build()
        return _Crop!!
    }

@Suppress("ObjectPropertyName")
private var _Crop: ImageVector? = null
