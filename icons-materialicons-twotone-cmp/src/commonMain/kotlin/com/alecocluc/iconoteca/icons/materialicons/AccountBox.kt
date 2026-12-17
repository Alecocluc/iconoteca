package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.AccountBox: ImageVector
    get() {
        if (_AccountBox != null) {
            return _AccountBox!!
        }
        _AccountBox = ImageVector.Builder(
            name = "AccountBox",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(5f, 17.86f)
                curveTo(6.8f, 16.09f, 9.27f, 15f, 12f, 15f)
                reflectiveCurveToRelative(5.2f, 1.09f, 7f, 2.86f)
                verticalLineTo(5f)
                horizontalLineTo(5f)
                verticalLineToRelative(12.86f)
                close()
                moveTo(12f, 6f)
                curveToRelative(1.93f, 0f, 3.5f, 1.57f, 3.5f, 3.5f)
                reflectiveCurveTo(13.93f, 13f, 12f, 13f)
                reflectiveCurveToRelative(-3.5f, -1.57f, -3.5f, -3.5f)
                reflectiveCurveTo(10.07f, 6f, 12f, 6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 3f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-2f, 16f)
                horizontalLineTo(7f)
                verticalLineToRelative(-0.24f)
                curveTo(8.42f, 17.62f, 10.16f, 17f, 12f, 17f)
                reflectiveCurveToRelative(3.58f, 0.62f, 5f, 1.76f)
                verticalLineTo(19f)
                close()
                moveToRelative(2f, -1.14f)
                curveTo(17.2f, 16.09f, 14.73f, 15f, 12f, 15f)
                reflectiveCurveToRelative(-5.2f, 1.09f, -7f, 2.86f)
                verticalLineTo(5f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(12.86f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 13f)
                curveToRelative(1.93f, 0f, 3.5f, -1.57f, 3.5f, -3.5f)
                reflectiveCurveTo(13.93f, 6f, 12f, 6f)
                reflectiveCurveTo(8.5f, 7.57f, 8.5f, 9.5f)
                reflectiveCurveTo(10.07f, 13f, 12f, 13f)
                close()
                moveToRelative(0f, -5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveTo(12.83f, 11f, 12f, 11f)
                reflectiveCurveToRelative(-1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveTo(11.17f, 8f, 12f, 8f)
                close()
            }
        }.build()
        return _AccountBox!!
    }

@Suppress("ObjectPropertyName")
private var _AccountBox: ImageVector? = null
