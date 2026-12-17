package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.LessThanEqual: ImageVector
    get() {
        if (_LessThanEqual != null) {
            return _LessThanEqual!!
        }
        _LessThanEqual = ImageVector.Builder(
            name = "LessThanEqual",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(426.1f, 94.4f)
                curveToRelative(16.8f, -5.6f, 25.8f, -23.7f, 20.2f, -40.5f)
                reflectiveCurveToRelative(-23.7f, -25.8f, -40.5f, -20.2f)
                lineToRelative(-384f, 128f)
                curveTo(8.8f, 166f, 0f, 178.2f, 0f, 192f)
                reflectiveCurveToRelative(8.8f, 26f, 21.9f, 30.4f)
                lineToRelative(384f, 128f)
                curveToRelative(16.8f, 5.6f, 34.9f, -3.5f, 40.5f, -20.2f)
                reflectiveCurveToRelative(-3.5f, -34.9f, -20.2f, -40.5f)
                lineTo(133.2f, 192f)
                lineTo(426.1f, 94.4f)
                close()
                moveTo(32f, 416f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(384f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineTo(32f, 416f)
                close()
            }
        }.build()
        return _LessThanEqual!!
    }

@Suppress("ObjectPropertyName")
private var _LessThanEqual: ImageVector? = null
