package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.CameraRear: ImageVector
    get() {
        if (_CameraRear != null) {
            return _CameraRear!!
        }
        _CameraRear = ImageVector.Builder(
            name = "CameraRear",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(7f, 16f)
                horizontalLineToRelative(10f)
                verticalLineTo(2f)
                horizontalLineTo(7f)
                verticalLineToRelative(14f)
                close()
                moveToRelative(4.99f, -13f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                curveTo(14f, 6.1f, 13.1f, 7f, 12f, 7f)
                curveToRelative(-1.11f, 0f, -2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.89f, -2f, 1.99f, -2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 20f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2f)
                lineToRelative(3f, -3f)
                lineToRelative(-3f, -3f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(9f, 0f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(5f, -18f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(7f)
                curveTo(5.9f, 0f, 5f, 0.9f, 5f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(10f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(2f)
                close()
                moveToRelative(-2f, 14f)
                horizontalLineTo(7f)
                verticalLineTo(2f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(14f)
                close()
                moveToRelative(-5f, -9f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 1.99f, -2f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                reflectiveCurveTo(10f, 3.9f, 10f, 5f)
                reflectiveCurveToRelative(0.89f, 2f, 2f, 2f)
                close()
            }
        }.build()
        return _CameraRear!!
    }

@Suppress("ObjectPropertyName")
private var _CameraRear: ImageVector? = null
