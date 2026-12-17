package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Tripdotcom: ImageVector
    get() {
        if (_Tripdotcom != null) {
            return _Tripdotcom!!
        }
        _Tripdotcom = ImageVector.Builder(
            name = "Tripdotcom",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.834f, 9.002f)
                curveToRelative(-0.68f, 0f, -1.29f, 0.31f, -1.707f, 0.799f)
                verticalLineToRelative(-0.514f)
                horizontalLineToRelative(-1.708f)
                verticalLineToRelative(8.348f)
                horizontalLineToRelative(1.897f)
                verticalLineToRelative(-2.923f)
                curveToRelative(0.416f, 0.344f, 0.943f, 0.551f, 1.518f, 0.551f)
                curveToRelative(1.677f, 0f, 3.036f, -1.401f, 3.036f, -3.13f)
                reflectiveCurveToRelative(-1.36f, -3.13f, -3.036f, -3.13f)
                close()
                moveToRelative(-0.19f, 4.516f)
                curveToRelative(-0.733f, 0f, -1.328f, -0.62f, -1.328f, -1.385f)
                reflectiveCurveToRelative(0.595f, -1.385f, 1.328f, -1.385f)
                curveToRelative(0.734f, 0f, 1.328f, 0.62f, 1.328f, 1.385f)
                reflectiveCurveToRelative(-0.594f, 1.385f, -1.328f, 1.385f)
                close()
                moveToRelative(6.356f, 0.607f)
                arcToRelative(1.138f, 1.138f, 0f, true, true, -2.277f, 0f)
                arcToRelative(1.138f, 1.138f, 0f, false, true, 2.277f, 0f)
                close()
                moveTo(13.205f, 7.428f)
                arcToRelative(1.062f, 1.062f, 0f, true, true, -2.125f, 0f)
                arcToRelative(1.062f, 1.062f, 0f, false, true, 2.125f, 0f)
                close()
                moveToRelative(-2.011f, 1.859f)
                horizontalLineToRelative(1.897f)
                verticalLineToRelative(5.692f)
                horizontalLineToRelative(-1.897f)
                verticalLineTo(9.287f)
                close()
                moveTo(6.83f, 8.225f)
                horizontalLineTo(4.364f)
                verticalLineToRelative(6.754f)
                horizontalLineTo(2.466f)
                verticalLineTo(8.225f)
                horizontalLineTo(0f)
                verticalLineTo(6.63f)
                horizontalLineToRelative(6.83f)
                verticalLineToRelative(1.594f)
                close()
                moveToRelative(3.035f, 1.033f)
                curveToRelative(0.13f, 0f, 0.255f, 0.012f, 0.38f, 0.03f)
                verticalLineToRelative(1.74f)
                arcToRelative(1.55f, 1.55f, 0f, false, false, -0.297f, -0.031f)
                curveToRelative(-0.88f, 0f, -1.594f, 0.612f, -1.594f, 1.593f)
                verticalLineToRelative(2.389f)
                horizontalLineTo(6.451f)
                verticalLineTo(9.287f)
                horizontalLineToRelative(1.707f)
                verticalLineToRelative(0.9f)
                curveToRelative(0.363f, -0.558f, 0.991f, -0.93f, 1.707f, -0.93f)
                close()
            }
        }.build()
        return _Tripdotcom!!
    }

@Suppress("ObjectPropertyName")
private var _Tripdotcom: ImageVector? = null
