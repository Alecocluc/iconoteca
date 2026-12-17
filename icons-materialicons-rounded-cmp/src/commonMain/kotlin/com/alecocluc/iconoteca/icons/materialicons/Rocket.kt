package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Rocket: ImageVector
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
                moveTo(11.41f, 2.87f)
                arcToRelative(0.99f, 0.99f, 0f, false, true, 1.18f, 0f)
                curveToRelative(1.22f, 0.88f, 3.91f, 3.59f, 3.91f, 10.13f)
                curveToRelative(0f, 2.16f, -0.78f, 4.76f, -1.36f, 6.35f)
                curveToRelative(-0.14f, 0.39f, -0.51f, 0.65f, -0.93f, 0.65f)
                horizontalLineTo(9.8f)
                curveToRelative(-0.42f, 0f, -0.8f, -0.26f, -0.94f, -0.65f)
                curveTo(8.28f, 17.76f, 7.5f, 15.16f, 7.5f, 13f)
                curveToRelative(0f, -6.54f, 2.69f, -9.25f, 3.91f, -10.13f)
                close()
                moveTo(14f, 11f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                close()
                moveToRelative(-6.31f, 9.52f)
                curveToRelative(-0.48f, -1.23f, -1.52f, -4.17f, -1.67f, -6.87f)
                lineToRelative(-1.13f, 0.75f)
                curveToRelative(-0.56f, 0.38f, -0.89f, 1f, -0.89f, 1.67f)
                verticalLineToRelative(4.45f)
                curveToRelative(0f, 0.71f, 0.71f, 1.19f, 1.37f, 0.93f)
                lineToRelative(2.32f, -0.93f)
                close()
                moveToRelative(12.31f, 0f)
                verticalLineToRelative(-4.45f)
                curveToRelative(0f, -0.67f, -0.33f, -1.29f, -0.89f, -1.66f)
                lineToRelative(-1.13f, -0.75f)
                curveToRelative(-0.15f, 2.69f, -1.2f, 5.64f, -1.67f, 6.87f)
                lineToRelative(2.32f, 0.93f)
                curveToRelative(0.66f, 0.25f, 1.37f, -0.23f, 1.37f, -0.94f)
                close()
            }
        }.build()
        return _Rocket!!
    }

@Suppress("ObjectPropertyName")
private var _Rocket: ImageVector? = null
