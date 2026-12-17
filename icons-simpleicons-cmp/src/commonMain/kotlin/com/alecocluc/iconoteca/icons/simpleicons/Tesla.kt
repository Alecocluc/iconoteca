package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Tesla: ImageVector
    get() {
        if (_Tesla != null) {
            return _Tesla!!
        }
        _Tesla = ImageVector.Builder(
            name = "Tesla",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 5.362f)
                lineToRelative(2.475f, -3.026f)
                reflectiveCurveToRelative(4.245f, 0.09f, 8.471f, 2.054f)
                curveToRelative(-1.082f, 1.636f, -3.231f, 2.438f, -3.231f, 2.438f)
                curveToRelative(-0.146f, -1.439f, -1.154f, -1.79f, -4.354f, -1.79f)
                lineTo(12f, 24f)
                lineTo(8.619f, 5.034f)
                curveToRelative(-3.18f, 0f, -4.188f, 0.354f, -4.335f, 1.792f)
                curveToRelative(0f, 0f, -2.146f, -0.795f, -3.229f, -2.43f)
                curveTo(5.28f, 2.431f, 9.525f, 2.34f, 9.525f, 2.34f)
                lineTo(12f, 5.362f)
                lineToRelative(-0.004f, 0.002f)
                horizontalLineTo(12f)
                verticalLineToRelative(-0.002f)
                close()
                moveToRelative(0f, -3.899f)
                curveToRelative(3.415f, -0.03f, 7.326f, 0.528f, 11.328f, 2.28f)
                curveToRelative(0.535f, -0.968f, 0.672f, -1.395f, 0.672f, -1.395f)
                curveTo(19.625f, 0.612f, 15.528f, 0.015f, 12f, 0f)
                curveTo(8.472f, 0.015f, 4.375f, 0.61f, 0f, 2.349f)
                curveToRelative(0f, 0f, 0.195f, 0.525f, 0.672f, 1.396f)
                curveTo(4.674f, 1.989f, 8.585f, 1.435f, 12f, 1.46f)
                verticalLineToRelative(0.003f)
                close()
            }
        }.build()
        return _Tesla!!
    }

@Suppress("ObjectPropertyName")
private var _Tesla: ImageVector? = null
