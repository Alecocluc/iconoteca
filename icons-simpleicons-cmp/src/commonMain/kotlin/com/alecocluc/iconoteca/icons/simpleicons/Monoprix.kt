package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Monoprix: ImageVector
    get() {
        if (_Monoprix != null) {
            return _Monoprix!!
        }
        _Monoprix = ImageVector.Builder(
            name = "Monoprix",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.072f, 8.042f)
                curveTo(21.072f, 3.612f, 16.981f, 0f, 12f, 0f)
                curveTo(6.991f, 0f, 2.928f, 3.612f, 2.928f, 8.042f)
                reflectiveCurveTo(6.99f, 16.085f, 12f, 16.085f)
                curveToRelative(0.282f, 0f, 0.564f, -0.029f, 0.847f, -0.043f)
                curveToRelative(0.62f, 0.339f, 0.747f, 0.706f, 0.761f, 0.988f)
                curveToRelative(0.142f, 1.608f, -2.44f, 5.08f, -4.303f, 6.49f)
                lineToRelative(0.254f, 0.48f)
                curveToRelative(0.113f, -0.028f, 10.723f, -3.47f, 11.429f, -15.026f)
                curveToRelative(0.056f, -0.283f, 0.07f, -0.565f, 0.084f, -0.875f)
                verticalLineToRelative(-0.043f)
                close()
            }
        }.build()
        return _Monoprix!!
    }

@Suppress("ObjectPropertyName")
private var _Monoprix: ImageVector? = null
