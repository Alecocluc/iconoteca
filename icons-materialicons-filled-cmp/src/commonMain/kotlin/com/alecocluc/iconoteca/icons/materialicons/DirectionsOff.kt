package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.DirectionsOff: ImageVector
    get() {
        if (_DirectionsOff != null) {
            return _DirectionsOff!!
        }
        _DirectionsOff = ImageVector.Builder(
            name = "DirectionsOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.83f, 10f)
                horizontalLineToRelative(0.67f)
                verticalLineTo(7.5f)
                lineTo(17f, 11f)
                lineToRelative(-1.59f, 1.59f)
                lineTo(18.83f, 16f)
                lineToRelative(2.59f, -2.59f)
                curveToRelative(0.78f, -0.78f, 0.78f, -2.05f, 0f, -2.83f)
                lineToRelative(-7.99f, -8f)
                curveToRelative(-0.78f, -0.78f, -2.05f, -0.78f, -2.83f, 0f)
                lineTo(8f, 5.17f)
                lineTo(12.83f, 10f)
                close()
                moveTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineTo(5.17f, 8f)
                lineToRelative(-2.59f, 2.59f)
                curveToRelative(-0.78f, 0.78f, -0.78f, 2.05f, 0f, 2.83f)
                lineToRelative(8.01f, 8f)
                curveToRelative(0.78f, 0.78f, 2.05f, 0.78f, 2.83f, 0f)
                lineTo(16f, 18.83f)
                lineToRelative(3.78f, 3.78f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                close()
                moveTo(10f, 15f)
                horizontalLineTo(8f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.05f, 0.02f, -0.09f, 0.03f, -0.14f)
                lineTo(10f, 12.83f)
                verticalLineTo(15f)
                close()
            }
        }.build()
        return _DirectionsOff!!
    }

@Suppress("ObjectPropertyName")
private var _DirectionsOff: ImageVector? = null
