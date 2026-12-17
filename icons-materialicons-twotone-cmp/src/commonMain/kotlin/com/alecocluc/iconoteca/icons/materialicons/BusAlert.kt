package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.BusAlert: ImageVector
    get() {
        if (_BusAlert != null) {
            return _BusAlert!!
        }
        _BusAlert = ImageVector.Builder(
            name = "BusAlert",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-3f)
                horizontalLineTo(4f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(9.5f, -2f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                reflectiveCurveToRelative(-1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f)
                close()
                moveToRelative(-7f, 0f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveTo(7.33f, 17f, 6.5f, 17f)
                reflectiveCurveTo(5f, 16.33f, 5f, 15.5f)
                reflectiveCurveTo(5.67f, 14f, 6.5f, 14f)
                close()
                moveTo(4.43f, 6f)
                horizontalLineTo(11f)
                curveToRelative(0f, -0.33f, 0.03f, -0.66f, 0.08f, -0.98f)
                curveToRelative(-3.68f, -0.11f, -5.83f, 0.27f, -6.65f, 0.98f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 11f)
                verticalLineTo(8f)
                horizontalLineToRelative(7.29f)
                curveTo(11.1f, 7.37f, 11f, 6.7f, 11f, 6f)
                horizontalLineTo(4.43f)
                curveToRelative(0.83f, -0.71f, 2.98f, -1.09f, 6.65f, -0.98f)
                curveToRelative(0.1f, -0.7f, 0.3f, -1.37f, 0.59f, -1.99f)
                curveTo(2.97f, 2.67f, 2f, 5.02f, 2f, 7f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.95f, 0.38f, 1.81f, 1f, 2.44f)
                verticalLineTo(21f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-2.06f)
                curveToRelative(0.62f, -0.63f, 1f, -1.49f, 1f, -2.44f)
                verticalLineTo(13f)
                curveToRelative(-1.91f, 0f, -3.63f, -0.76f, -4.89f, -2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(12f, 5f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                horizontalLineTo(6f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 15.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 15.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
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
                moveToRelative(0.5f, 8f)
                horizontalLineToRelative(-1f)
                verticalLineTo(8f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(0f, -2f)
                horizontalLineToRelative(-1f)
                verticalLineTo(3f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(4f)
                close()
            }
        }.build()
        return _BusAlert!!
    }

@Suppress("ObjectPropertyName")
private var _BusAlert: ImageVector? = null
