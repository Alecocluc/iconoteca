package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Rocket: ImageVector
    get() {
        if (_Rocket != null) {
            return _Rocket!!
        }
        _Rocket = ImageVector.Builder(
            name = "Rocket",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(7.98f, 18.25f)
                curveToRelative(-0.29f, -0.9f, -0.57f, -1.94f, -0.76f, -3f)
                lineTo(6f, 16.07f)
                verticalLineToRelative(2.98f)
                lineToRelative(1.98f, -0.8f)
                close()
                moveTo(12f, 4.36f)
                reflectiveCurveTo(9f, 6.38f, 9f, 13f)
                curveToRelative(0f, 2.25f, 1f, 5f, 1f, 5f)
                horizontalLineToRelative(4f)
                reflectiveCurveToRelative(1f, -2.75f, 1f, -5f)
                curveToRelative(0f, -6.62f, -3f, -8.64f, -3f, -8.64f)
                close()
                moveTo(12f, 13f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                close()
                moveToRelative(6f, 6.05f)
                verticalLineToRelative(-2.98f)
                lineToRelative(-1.22f, -0.81f)
                curveToRelative(-0.19f, 1.05f, -0.47f, 2.1f, -0.76f, 3f)
                lineToRelative(1.98f, 0.79f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 11f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                close()
                moveToRelative(-6.02f, 7.25f)
                curveToRelative(-0.29f, -0.9f, -0.57f, -1.94f, -0.76f, -3f)
                lineTo(6f, 16.07f)
                verticalLineToRelative(2.98f)
                lineToRelative(1.98f, -0.8f)
                close()
                moveTo(12f, 2f)
                reflectiveCurveToRelative(5f, 2f, 5f, 11f)
                lineToRelative(2.11f, 1.41f)
                curveToRelative(0.56f, 0.37f, 0.89f, 1f, 0.89f, 1.66f)
                verticalLineTo(22f)
                lineToRelative(-5f, -2f)
                horizontalLineTo(9f)
                lineToRelative(-5f, 2f)
                verticalLineToRelative(-5.93f)
                curveToRelative(0f, -0.67f, 0.33f, -1.29f, 0.89f, -1.66f)
                lineTo(7f, 13f)
                curveToRelative(0f, -9f, 5f, -11f, 5f, -11f)
                close()
                moveToRelative(0f, 2.36f)
                reflectiveCurveTo(9f, 6.38f, 9f, 13f)
                curveToRelative(0f, 2.25f, 1f, 5f, 1f, 5f)
                horizontalLineToRelative(4f)
                reflectiveCurveToRelative(1f, -2.75f, 1f, -5f)
                curveToRelative(0f, -6.62f, -3f, -8.64f, -3f, -8.64f)
                close()
                moveToRelative(6f, 14.69f)
                verticalLineToRelative(-2.98f)
                lineToRelative(-1.22f, -0.81f)
                curveToRelative(-0.19f, 1.05f, -0.47f, 2.1f, -0.76f, 3f)
                lineToRelative(1.98f, 0.79f)
                close()
            }
        }.build()
        return _Rocket!!
    }

@Suppress("ObjectPropertyName")
private var _Rocket: ImageVector? = null
