package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Erlang: ImageVector
    get() {
        if (_Erlang != null) {
            return _Erlang!!
        }
        _Erlang = ImageVector.Builder(
            name = "Erlang",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.859f, 7.889f)
                curveToRelative(0.154f, -1.863f, 1.623f, -3.115f, 3.344f, -3.119f)
                curveToRelative(1.734f, 0.004f, 2.986f, 1.256f, 3.029f, 3.119f)
                close()
                moveToRelative(12.11f, 11.707f)
                curveToRelative(0.802f, -0.86f, 1.52f, -1.872f, 2.172f, -3.03f)
                lineToRelative(-3.616f, -1.807f)
                curveToRelative(-1.27f, 2.064f, -3.127f, 3.965f, -5.694f, 3.977f)
                curveToRelative(-3.738f, -0.012f, -5.206f, -3.208f, -5.198f, -7.322f)
                horizontalLineToRelative(13.966f)
                curveToRelative(0.019f, -0.464f, 0.019f, -0.68f, 0f, -0.904f)
                curveToRelative(0.091f, -2.447f, -0.558f, -4.504f, -1.737f, -6.106f)
                lineToRelative(-0.007f, 0.005f)
                horizontalLineTo(24f)
                verticalLineToRelative(15.186f)
                horizontalLineToRelative(-3.039f)
                close()
                moveToRelative(-17.206f, -0.001f)
                curveTo(1.901f, 17.62f, 0.811f, 14.894f, 0.813f, 11.64f)
                curveToRelative(-0.002f, -2.877f, 0.902f, -5.35f, 2.456f, -7.232f)
                horizontalLineTo(0f)
                verticalLineToRelative(15.187f)
                horizontalLineToRelative(3.761f)
                close()
            }
        }.build()
        return _Erlang!!
    }

@Suppress("ObjectPropertyName")
private var _Erlang: ImageVector? = null
