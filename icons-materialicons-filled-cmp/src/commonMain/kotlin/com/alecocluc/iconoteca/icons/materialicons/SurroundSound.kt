package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.SurroundSound: ImageVector
    get() {
        if (_SurroundSound != null) {
            return _SurroundSound!!
        }
        _SurroundSound = ImageVector.Builder(
            name = "SurroundSound",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 4f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveTo(7.76f, 16.24f)
                lineToRelative(-1.41f, 1.41f)
                arcTo(7.909f, 7.909f, 0f, false, true, 4f, 12f)
                curveToRelative(0f, -2.05f, 0.78f, -4.1f, 2.34f, -5.66f)
                lineToRelative(1.41f, 1.41f)
                curveTo(6.59f, 8.93f, 6f, 10.46f, 6f, 12f)
                reflectiveCurveToRelative(0.59f, 3.07f, 1.76f, 4.24f)
                close()
                moveTo(12f, 16f)
                curveToRelative(-2.21f, 0f, -4f, -1.79f, -4f, -4f)
                reflectiveCurveToRelative(1.79f, -4f, 4f, -4f)
                reflectiveCurveToRelative(4f, 1.79f, 4f, 4f)
                reflectiveCurveToRelative(-1.79f, 4f, -4f, 4f)
                close()
                moveToRelative(5.66f, 1.66f)
                lineToRelative(-1.41f, -1.41f)
                curveTo(17.41f, 15.07f, 18f, 13.54f, 18f, 12f)
                reflectiveCurveToRelative(-0.59f, -3.07f, -1.76f, -4.24f)
                lineToRelative(1.41f, -1.41f)
                arcTo(7.909f, 7.909f, 0f, false, true, 20f, 12f)
                curveToRelative(0f, 2.05f, -0.78f, 4.1f, -2.34f, 5.66f)
                close()
                moveTo(12f, 10f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                close()
            }
        }.build()
        return _SurroundSound!!
    }

@Suppress("ObjectPropertyName")
private var _SurroundSound: ImageVector? = null
