package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.GreaterThanEqual: ImageVector
    get() {
        if (_GreaterThanEqual != null) {
            return _GreaterThanEqual!!
        }
        _GreaterThanEqual = ImageVector.Builder(
            name = "GreaterThanEqual",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.9f, 94.4f)
                curveTo(5.1f, 88.8f, -3.9f, 70.6f, 1.7f, 53.9f)
                reflectiveCurveTo(25.4f, 28.1f, 42.1f, 33.6f)
                lineToRelative(384f, 128f)
                curveTo(439.2f, 166f, 448f, 178.2f, 448f, 192f)
                reflectiveCurveToRelative(-8.8f, 26f, -21.9f, 30.4f)
                lineToRelative(-384f, 128f)
                curveToRelative(-16.8f, 5.6f, -34.9f, -3.5f, -40.5f, -20.2f)
                reflectiveCurveToRelative(3.5f, -34.9f, 20.2f, -40.5f)
                lineTo(314.8f, 192f)
                lineTo(21.9f, 94.4f)
                close()
                moveTo(416f, 416f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(32f, 480f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(384f, 0f)
                close()
            }
        }.build()
        return _GreaterThanEqual!!
    }

@Suppress("ObjectPropertyName")
private var _GreaterThanEqual: ImageVector? = null
