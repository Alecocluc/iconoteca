package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.ArrowCircleLeft: ImageVector
    get() {
        if (_ArrowCircleLeft != null) {
            return _ArrowCircleLeft!!
        }
        _ArrowCircleLeft = ImageVector.Builder(
            name = "ArrowCircleLeft",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 12f)
                curveToRelative(0f, 5.52f, 4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                reflectiveCurveTo(2f, 6.48f, 2f, 12f)
                close()
                moveToRelative(10f, -1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(3f)
                lineToRelative(-4f, -4f)
                lineToRelative(4f, -4f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _ArrowCircleLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleLeft: ImageVector? = null
