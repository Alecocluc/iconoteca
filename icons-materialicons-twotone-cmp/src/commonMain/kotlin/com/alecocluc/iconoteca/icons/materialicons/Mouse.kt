package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Mouse: ImageVector
    get() {
        if (_Mouse != null) {
            return _Mouse!!
        }
        _Mouse = ImageVector.Builder(
            name = "Mouse",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(13f, 3.16f)
                verticalLineTo(9f)
                horizontalLineToRelative(5f)
                arcToRelative(6.005f, 6.005f, 0f, false, false, -5f, -5.84f)
                close()
                moveToRelative(-2f, 0f)
                curveTo(8.19f, 3.63f, 6.04f, 6.06f, 6f, 9f)
                horizontalLineToRelative(5f)
                verticalLineTo(3.16f)
                close()
                moveTo(11f, 11f)
                horizontalLineTo(6f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 3.31f, 2.69f, 6f, 6f, 6f)
                reflectiveCurveToRelative(6f, -2.69f, 6f, -6f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 9f)
                curveToRelative(-0.04f, -4.39f, -3.6f, -7.93f, -8f, -7.93f)
                reflectiveCurveTo(4.04f, 4.61f, 4f, 9f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 4.42f, 3.58f, 8f, 8f, 8f)
                reflectiveCurveToRelative(8f, -3.58f, 8f, -8f)
                verticalLineTo(9f)
                close()
                moveToRelative(-7f, -5.84f)
                curveToRelative(2.81f, 0.47f, 4.96f, 2.9f, 5f, 5.84f)
                horizontalLineToRelative(-5f)
                verticalLineTo(3.16f)
                close()
                moveToRelative(-2f, 0f)
                verticalLineTo(9f)
                horizontalLineTo(6f)
                arcToRelative(6.005f, 6.005f, 0f, false, true, 5f, -5.84f)
                close()
                moveTo(18f, 15f)
                curveToRelative(0f, 3.31f, -2.69f, 6f, -6f, 6f)
                reflectiveCurveToRelative(-6f, -2.69f, -6f, -6f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(4f)
                close()
            }
        }.build()
        return _Mouse!!
    }

@Suppress("ObjectPropertyName")
private var _Mouse: ImageVector? = null
