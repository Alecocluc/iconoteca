package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.RailwayAlert: ImageVector
    get() {
        if (_RailwayAlert != null) {
            return _RailwayAlert!!
        }
        _RailwayAlert = ImageVector.Builder(
            name = "RailwayAlert",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 11f)
                verticalLineTo(8f)
                horizontalLineToRelative(7.29f)
                curveToRelative(-0.77f, -2.6f, 0.21f, -4.61f, 0.37f, -4.97f)
                curveTo(2.97f, 2.67f, 2f, 5.02f, 2f, 7f)
                verticalLineToRelative(9.5f)
                curveTo(2f, 18.43f, 3.57f, 20f, 5.5f, 20f)
                lineTo(4f, 21f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-1f)
                lineToRelative(-1.5f, -1f)
                curveToRelative(1.93f, 0f, 3.5f, -1.57f, 3.5f, -3.5f)
                verticalLineTo(13f)
                curveToRelative(-1.91f, 0f, -3.63f, -0.76f, -4.89f, -2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(6f, 6f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveTo(9.17f, 14f, 10f, 14f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveTo(10.83f, 17f, 10f, 17f)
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
        return _RailwayAlert!!
    }

@Suppress("ObjectPropertyName")
private var _RailwayAlert: ImageVector? = null
