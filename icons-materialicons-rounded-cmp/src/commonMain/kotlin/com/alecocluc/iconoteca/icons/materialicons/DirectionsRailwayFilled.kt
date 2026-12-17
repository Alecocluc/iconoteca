package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.DirectionsRailwayFilled: ImageVector
    get() {
        if (_DirectionsRailwayFilled != null) {
            return _DirectionsRailwayFilled!!
        }
        _DirectionsRailwayFilled = ImageVector.Builder(
            name = "DirectionsRailwayFilled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveToRelative(-4f, 0f, -8f, 0.5f, -8f, 4f)
                verticalLineToRelative(9.5f)
                curveTo(4f, 17.43f, 5.57f, 19f, 7.5f, 19f)
                lineToRelative(-1.21f, 0.81f)
                arcTo(0.649f, 0.649f, 0f, false, false, 6.65f, 21f)
                horizontalLineToRelative(10.7f)
                arcToRelative(0.649f, 0.649f, 0f, false, false, 0.36f, -1.19f)
                lineTo(16.5f, 19f)
                curveToRelative(1.93f, 0f, 3.5f, -1.57f, 3.5f, -3.5f)
                verticalLineTo(6f)
                curveToRelative(0f, -3.5f, -3.58f, -4f, -8f, -4f)
                close()
                moveToRelative(0f, 14f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveTo(11.17f, 13f, 12f, 13f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveTo(12.83f, 16f, 12f, 16f)
                close()
                moveToRelative(6f, -6f)
                horizontalLineTo(6f)
                verticalLineTo(7f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _DirectionsRailwayFilled!!
    }

@Suppress("ObjectPropertyName")
private var _DirectionsRailwayFilled: ImageVector? = null
