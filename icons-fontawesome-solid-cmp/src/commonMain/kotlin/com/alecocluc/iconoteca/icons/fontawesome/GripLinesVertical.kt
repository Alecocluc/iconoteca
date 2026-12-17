package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.GripLinesVertical: ImageVector
    get() {
        if (_GripLinesVertical != null) {
            return _GripLinesVertical!!
        }
        _GripLinesVertical = ImageVector.Builder(
            name = "GripLinesVertical",
            defaultWidth = 192.dp,
            defaultHeight = 512.dp,
            viewportWidth = 192f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 64f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveTo(0f, 46.3f, 0f, 64f)
                lineTo(0f, 448f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineTo(64f, 64f)
                close()
                moveToRelative(128f, 0f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 384f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -384f)
                close()
            }
        }.build()
        return _GripLinesVertical!!
    }

@Suppress("ObjectPropertyName")
private var _GripLinesVertical: ImageVector? = null
