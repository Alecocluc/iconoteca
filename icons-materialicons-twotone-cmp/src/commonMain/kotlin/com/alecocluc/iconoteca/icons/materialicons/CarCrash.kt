package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.CarCrash: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(17.91f, 13f)
                curveToRelative(0.06f, 0.16f, 0.09f, 0.33f, 0.09f, 0.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                reflectiveCurveToRelative(-1.5f, -0.67f, -1.5f, -1.5f)
                curveToRelative(0f, -0.39f, 0.15f, -0.74f, 0.39f, -1f)
                arcTo(7.16f, 7.16f, 0f, false, true, 13.1f, 11f)
                horizontalLineTo(5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(-3.07f)
                curveToRelative(-0.33f, 0.05f, -0.61f, 0.07f, -1.09f, 0.07f)
                close()
                moveTo(7.5f, 15f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveTo(6.67f, 12f, 7.5f, 12f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveTo(8.33f, 15f, 7.5f, 15f)
                close()
            }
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
                moveTo(6f, 13.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveTo(8.33f, 15f, 7.5f, 15f)
                reflectiveCurveTo(6f, 14.33f, 6f, 13.5f)
                close()
                moveToRelative(13f, -0.57f)
                arcToRelative(6.72f, 6.72f, 0f, false, false, 2f, -0.6f)
                verticalLineTo(19f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineToRelative(-1f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-1f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineTo(4f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-8f)
                lineToRelative(2.08f, -5.99f)
                curveTo(5.29f, 4.42f, 5.84f, 4f, 6.5f, 4f)
                horizontalLineToRelative(4.79f)
                curveToRelative(-0.19f, 0.63f, -0.29f, 1.31f, -0.29f, 2f)
                horizontalLineTo(6.85f)
                lineTo(5.81f, 9f)
                horizontalLineToRelative(5.86f)
                curveToRelative(0.36f, 0.75f, 0.84f, 1.43f, 1.43f, 2f)
                horizontalLineTo(5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(-3.07f)
                close()
                moveToRelative(-1.09f, 0.07f)
                arcToRelative(6.92f, 6.92f, 0f, false, true, -2.53f, -0.51f)
                curveToRelative(-0.23f, 0.27f, -0.38f, 0.62f, -0.38f, 1.01f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                reflectiveCurveToRelative(1.5f, -0.67f, 1.5f, -1.5f)
                curveToRelative(0f, -0.18f, -0.03f, -0.34f, -0.09f, -0.5f)
                close()
            }
        }.build()
        return _CarCrash!!
    }

@Suppress("ObjectPropertyName")
private var _CarCrash: ImageVector? = null
