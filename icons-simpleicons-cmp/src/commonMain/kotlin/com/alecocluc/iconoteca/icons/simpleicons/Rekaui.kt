package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Rekaui: ImageVector
    get() {
        if (_Rekaui != null) {
            return _Rekaui!!
        }
        _Rekaui = ImageVector.Builder(
            name = "Rekaui",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.3478f, 1.3265f)
                curveToRelative(-0.6864f, 0f, -1.1148f, 0.744f, -0.77f, 1.3375f)
                lineToRelative(2.564f, 4.4157f)
                horizontalLineToRelative(7.9478f)
                curveToRelative(1.1216f, 0f, 1.8502f, 1.26f, 1.2908f, 2.2322f)
                lineToRelative(-3.9539f, 6.8691f)
                lineToRelative(3.4078f, 5.869f)
                arcToRelative(0.8903f, 0.8903f, 0f, false, false, 0.77f, 0.4431f)
                horizontalLineToRelative(5.5038f)
                curveToRelative(0.711f, 0f, 1.1352f, -0.7922f, 0.741f, -1.384f)
                lineToRelative(-3.6294f, -5.4496f)
                curveToRelative(-0.3177f, -0.477f, -0.089f, -1.1085f, 0.4021f, -1.362f)
                curveToRelative(1.1318f, -0.592f, 1.9681f, -1.4035f, 2.5131f, -2.4347f)
                curveToRelative(0.5467f, -1.0343f, 0.8215f, -2.2223f, 0.8215f, -3.5667f)
                curveToRelative(0f, -1.3443f, -0.2748f, -2.5402f, -0.8219f, -3.5899f)
                curveToRelative(-0.545f, -1.046f, -1.385f, -1.8689f, -2.5244f, -2.4681f)
                lineToRelative(-0.0006f, -0.0002f)
                curveToRelative(-1.1369f, -0.6054f, -2.5976f, -0.9114f, -4.388f, -0.9114f)
                close()
                moveTo(0.9908f, 7.5796f)
                curveToRelative(-0.761f, 0f, -1.237f, 0.8232f, -0.8574f, 1.4829f)
                lineToRelative(7.5494f, 13.1152f)
                curveToRelative(0.3805f, 0.661f, 1.3343f, 0.661f, 1.7148f, 0f)
                lineTo(16.947f, 9.0625f)
                curveToRelative(0.3796f, -0.6597f, -0.0963f, -1.4829f, -0.8574f, -1.4829f)
                close()
            }
        }.build()
        return _Rekaui!!
    }

@Suppress("ObjectPropertyName")
private var _Rekaui: ImageVector? = null
