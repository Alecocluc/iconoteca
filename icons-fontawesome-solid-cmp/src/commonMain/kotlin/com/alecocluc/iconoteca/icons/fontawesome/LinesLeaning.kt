package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.LinesLeaning: ImageVector
    get() {
        if (_LinesLeaning != null) {
            return _LinesLeaning!!
        }
        _LinesLeaning = ImageVector.Builder(
            name = "LinesLeaning",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190.4f, 74.1f)
                curveToRelative(5.6f, -16.8f, -3.5f, -34.9f, -20.2f, -40.5f)
                reflectiveCurveToRelative(-34.9f, 3.5f, -40.5f, 20.2f)
                lineToRelative(-128f, 384f)
                curveToRelative(-5.6f, 16.8f, 3.5f, 34.9f, 20.2f, 40.5f)
                reflectiveCurveToRelative(34.9f, -3.5f, 40.5f, -20.2f)
                lineToRelative(128f, -384f)
                close()
                moveToRelative(70.9f, -41.7f)
                curveToRelative(-17.4f, -2.9f, -33.9f, 8.9f, -36.8f, 26.3f)
                lineToRelative(-64f, 384f)
                curveToRelative(-2.9f, 17.4f, 8.9f, 33.9f, 26.3f, 36.8f)
                reflectiveCurveToRelative(33.9f, -8.9f, 36.8f, -26.3f)
                lineToRelative(64f, -384f)
                curveToRelative(2.9f, -17.4f, -8.9f, -33.9f, -26.3f, -36.8f)
                close()
                moveTo(352f, 32f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 384f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -384f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                close()
            }
        }.build()
        return _LinesLeaning!!
    }

@Suppress("ObjectPropertyName")
private var _LinesLeaning: ImageVector? = null
