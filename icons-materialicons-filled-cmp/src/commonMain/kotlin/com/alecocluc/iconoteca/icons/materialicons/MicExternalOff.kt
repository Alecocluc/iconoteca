package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.MicExternalOff: ImageVector
    get() {
        if (_MicExternalOff != null) {
            return _MicExternalOff!!
        }
        _MicExternalOff = ImageVector.Builder(
            name = "MicExternalOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.19f, 21.19f)
                lineTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineTo(5.17f, 8f)
                horizontalLineTo(4f)
                lineToRelative(1f, 10f)
                horizontalLineToRelative(1f)
                curveToRelative(0f, 2.21f, 1.79f, 4f, 4f, 4f)
                reflectiveCurveToRelative(4f, -1.79f, 4f, -4f)
                verticalLineToRelative(-1.17f)
                lineToRelative(5.78f, 5.78f)
                lineToRelative(1.41f, -1.42f)
                close()
                moveTo(12f, 18f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                horizontalLineToRelative(1f)
                lineToRelative(0.56f, -5.61f)
                lineTo(12f, 14.83f)
                verticalLineTo(18f)
                close()
                moveToRelative(2f, -12f)
                verticalLineToRelative(5.17f)
                lineToRelative(-2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -2.21f, 1.79f, -4f, 4f, -4f)
                reflectiveCurveToRelative(4f, 1.79f, 4f, 4f)
                verticalLineToRelative(11.17f)
                lineToRelative(-2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                close()
                moveToRelative(-4f, -1f)
                curveToRelative(0f, 0.62f, -0.2f, 1.18f, -0.52f, 1.66f)
                lineTo(5.33f, 2.51f)
                arcTo(2.996f, 2.996f, 0f, false, true, 10f, 5f)
                close()
            }
        }.build()
        return _MicExternalOff!!
    }

@Suppress("ObjectPropertyName")
private var _MicExternalOff: ImageVector? = null
