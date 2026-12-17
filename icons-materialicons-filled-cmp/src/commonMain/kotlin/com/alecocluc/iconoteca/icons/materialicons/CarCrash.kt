package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.CarCrash: ImageVector
    get() {
        if (_CarCrash != null) {
            return _CarCrash!!
        }
        _CarCrash = ImageVector.Builder(
            name = "CarCrash",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 1f)
                curveToRelative(-2.76f, 0f, -5f, 2.24f, -5f, 5f)
                reflectiveCurveToRelative(2.24f, 5f, 5f, 5f)
                reflectiveCurveToRelative(5f, -2.24f, 5f, -5f)
                reflectiveCurveToRelative(-2.24f, -5f, -5f, -5f)
                close()
                moveToRelative(0.5f, 6f)
                horizontalLineToRelative(-1f)
                verticalLineTo(3f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(0f, 1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-1f)
                verticalLineTo(8f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(-0.59f, 5f)
                curveToRelative(0.06f, 0.16f, 0.09f, 0.33f, 0.09f, 0.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                reflectiveCurveToRelative(-1.5f, -0.67f, -1.5f, -1.5f)
                curveToRelative(0f, -0.39f, 0.15f, -0.74f, 0.39f, -1.01f)
                arcTo(7.032f, 7.032f, 0f, false, true, 11.68f, 9f)
                horizontalLineTo(5.81f)
                lineToRelative(1.04f, -3f)
                horizontalLineTo(11f)
                curveToRelative(0f, -0.69f, 0.1f, -1.37f, 0.29f, -2f)
                horizontalLineTo(6.5f)
                curveToRelative(-0.66f, 0f, -1.21f, 0.42f, -1.42f, 1.01f)
                lineTo(3f, 11f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-6.68f)
                curveToRelative(-1.05f, 0.51f, -2.16f, 0.69f, -3.09f, 0.68f)
                close()
                moveTo(7.5f, 15f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveTo(6.67f, 12f, 7.5f, 12f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveTo(8.33f, 15f, 7.5f, 15f)
                close()
            }
        }.build()
        return _CarCrash!!
    }

@Suppress("ObjectPropertyName")
private var _CarCrash: ImageVector? = null
