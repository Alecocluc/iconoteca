package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.MicExternalOn: ImageVector
    get() {
        if (_MicExternalOn != null) {
            return _MicExternalOn!!
        }
        _MicExternalOn = ImageVector.Builder(
            name = "MicExternalOn",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(6.81f, 16f)
                horizontalLineToRelative(0.38f)
                lineToRelative(0.6f, -6f)
                horizontalLineTo(6.21f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.22f, 7f)
                curveToRelative(0.48f, -0.53f, 0.78f, -1.23f, 0.78f, -2f)
                curveToRelative(0f, -1.66f, -1.34f, -3f, -3f, -3f)
                reflectiveCurveTo(4f, 3.34f, 4f, 5f)
                curveToRelative(0f, 0.77f, 0.3f, 1.47f, 0.78f, 2f)
                horizontalLineToRelative(4.44f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 2f)
                curveToRelative(-2.21f, 0f, -4f, 1.79f, -4f, 4f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                horizontalLineToRelative(1f)
                lineToRelative(1f, -10f)
                horizontalLineTo(4f)
                lineToRelative(1f, 10f)
                horizontalLineToRelative(1f)
                curveToRelative(0f, 2.21f, 1.79f, 4f, 4f, 4f)
                reflectiveCurveToRelative(4f, -1.79f, 4f, -4f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(2f)
                verticalLineTo(6f)
                curveToRelative(0f, -2.21f, -1.79f, -4f, -4f, -4f)
                close()
                moveTo(7.19f, 16f)
                horizontalLineToRelative(-0.38f)
                lineToRelative(-0.6f, -6f)
                horizontalLineToRelative(1.58f)
                lineToRelative(-0.6f, 6f)
                close()
            }
        }.build()
        return _MicExternalOn!!
    }

@Suppress("ObjectPropertyName")
private var _MicExternalOn: ImageVector? = null
