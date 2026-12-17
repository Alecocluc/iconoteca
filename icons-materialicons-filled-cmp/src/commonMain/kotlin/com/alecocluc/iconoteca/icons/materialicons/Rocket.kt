package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Rocket: ImageVector
    get() {
        if (_Rocket != null) {
            return _Rocket!!
        }
        _Rocket = ImageVector.Builder(
            name = "Rocket",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2.5f)
                reflectiveCurveToRelative(4.5f, 2.04f, 4.5f, 10.5f)
                curveToRelative(0f, 2.49f, -1.04f, 5.57f, -1.6f, 7f)
                horizontalLineTo(9.1f)
                curveToRelative(-0.56f, -1.43f, -1.6f, -4.51f, -1.6f, -7f)
                curveTo(7.5f, 4.54f, 12f, 2.5f, 12f, 2.5f)
                close()
                moveToRelative(2f, 8.5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                close()
                moveToRelative(-6.31f, 9.52f)
                curveToRelative(-0.48f, -1.23f, -1.52f, -4.17f, -1.67f, -6.87f)
                lineToRelative(-1.13f, 0.75f)
                curveToRelative(-0.56f, 0.38f, -0.89f, 1f, -0.89f, 1.67f)
                verticalLineTo(22f)
                lineToRelative(3.69f, -1.48f)
                close()
                moveTo(20f, 22f)
                verticalLineToRelative(-5.93f)
                curveToRelative(0f, -0.67f, -0.33f, -1.29f, -0.89f, -1.66f)
                lineToRelative(-1.13f, -0.75f)
                curveToRelative(-0.15f, 2.69f, -1.2f, 5.64f, -1.67f, 6.87f)
                lineTo(20f, 22f)
                close()
            }
        }.build()
        return _Rocket!!
    }

@Suppress("ObjectPropertyName")
private var _Rocket: ImageVector? = null
