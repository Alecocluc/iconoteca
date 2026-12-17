package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Pivotaltracker: ImageVector
    get() {
        if (_Pivotaltracker != null) {
            return _Pivotaltracker!!
        }
        _Pivotaltracker = ImageVector.Builder(
            name = "Pivotaltracker",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.002f, 0f)
                curveToRelative(-6.617f, 0f, -12f, 5.382f, -12f, 11.998f)
                curveToRelative(0f, 6.618f, 5.384f, 12.002f, 12f, 12.002f)
                reflectiveCurveTo(24f, 18.616f, 24f, 11.998f)
                curveTo(24f, 5.382f, 18.619f, 0f, 12.002f, 0f)
                close()
                moveToRelative(0f, 2.43f)
                arcToRelative(9.568f, 9.568f, 0f, false, true, 9.568f, 9.568f)
                curveToRelative(0f, 5.286f, -4.283f, 9.572f, -9.568f, 9.572f)
                curveToRelative(-5.285f, 0f, -9.57f, -4.286f, -9.57f, -9.572f)
                curveToRelative(0f, -5.285f, 4.285f, -9.568f, 9.57f, -9.568f)
                close()
                moveToRelative(-0.135f, 1.31f)
                lineTo(8.822f, 5.498f)
                verticalLineTo(5.5f)
                lineToRelative(2.68f, 4.64f)
                curveToRelative(0.425f, -0.113f, 0.888f, -0.08f, 1.31f, 0.118f)
                lineToRelative(1.41f, -2.442f)
                lineToRelative(-2.355f, -4.076f)
                close()
                moveToRelative(4.17f, 2.256f)
                lineToRelative(-2.68f, 4.643f)
                curveToRelative(0.325f, 0.324f, 0.52f, 0.749f, 0.557f, 1.195f)
                horizontalLineToRelative(2.816f)
                lineToRelative(2.356f, -4.076f)
                lineToRelative(-3.049f, -1.762f)
                close()
                moveTo(4.781f, 7.984f)
                verticalLineToRelative(3.55f)
                horizontalLineToRelative(0.002f)
                verticalLineToRelative(-0.03f)
                horizontalLineToRelative(5.36f)
                arcToRelative(1.904f, 1.904f, 0f, false, true, 0.756f, -1.08f)
                lineTo(9.49f, 7.984f)
                horizontalLineTo(4.781f)
                close()
                moveToRelative(2.487f, 4.182f)
                lineTo(4.912f, 16.24f)
                lineToRelative(3.049f, 1.762f)
                lineToRelative(2.682f, -4.645f)
                arcToRelative(1.929f, 1.929f, 0f, false, true, -0.557f, -1.191f)
                horizontalLineTo(7.268f)
                close()
                moveToRelative(6.59f, 0.33f)
                arcToRelative(1.904f, 1.904f, 0f, false, true, -0.756f, 1.078f)
                lineToRelative(1.41f, 2.442f)
                horizontalLineToRelative(4.707f)
                verticalLineToRelative(-3.52f)
                horizontalLineToRelative(-5.362f)
                close()
                moveToRelative(-2.67f, 1.244f)
                lineToRelative(-1.41f, 2.442f)
                lineToRelative(2.353f, 4.076f)
                lineToRelative(3.049f, -1.76f)
                lineToRelative(-2.68f, -4.64f)
                curveToRelative(-0.425f, 0.114f, -0.89f, 0.08f, -1.313f, -0.118f)
                close()
            }
        }.build()
        return _Pivotaltracker!!
    }

@Suppress("ObjectPropertyName")
private var _Pivotaltracker: ImageVector? = null
