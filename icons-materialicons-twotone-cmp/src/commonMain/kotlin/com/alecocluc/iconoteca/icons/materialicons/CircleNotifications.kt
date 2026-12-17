package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.CircleNotifications: ImageVector
    get() {
        if (_CircleNotifications != null) {
            return _CircleNotifications!!
        }
        _CircleNotifications = ImageVector.Builder(
            name = "CircleNotifications",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 4f)
                curveToRelative(-4.41f, 0f, -8f, 3.59f, -8f, 8f)
                reflectiveCurveToRelative(3.59f, 8f, 8f, 8f)
                reflectiveCurveToRelative(8f, -3.59f, 8f, -8f)
                reflectiveCurveToRelative(-3.59f, -8f, -8f, -8f)
                close()
                moveToRelative(0f, 14.5f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                close()
                moveToRelative(5f, -2.5f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-2.61f)
                curveTo(8f, 9.27f, 9.03f, 7.47f, 11f, 7f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.57f, 0.43f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.43f, 1f, 1f)
                verticalLineTo(7f)
                curveToRelative(1.97f, 0.47f, 3f, 2.28f, 3f, 4.39f)
                verticalLineTo(14f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 18.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                horizontalLineToRelative(-3f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                close()
                moveTo(12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveToRelative(0f, 18f)
                curveToRelative(-4.41f, 0f, -8f, -3.59f, -8f, -8f)
                reflectiveCurveToRelative(3.59f, -8f, 8f, -8f)
                reflectiveCurveToRelative(8f, 3.59f, 8f, 8f)
                reflectiveCurveToRelative(-3.59f, 8f, -8f, 8f)
                close()
                moveToRelative(4f, -8.61f)
                curveToRelative(0f, -2.11f, -1.03f, -3.92f, -3f, -4.39f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.57f, -0.43f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.43f, -1f, 1f)
                verticalLineTo(7f)
                curveToRelative(-1.97f, 0.47f, -3f, 2.27f, -3f, 4.39f)
                verticalLineTo(14f)
                horizontalLineTo(7f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-2.61f)
                close()
                moveTo(14f, 14f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _CircleNotifications!!
    }

@Suppress("ObjectPropertyName")
private var _CircleNotifications: ImageVector? = null
