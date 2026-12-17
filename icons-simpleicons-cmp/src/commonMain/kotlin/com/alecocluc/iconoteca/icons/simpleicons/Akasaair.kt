package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Akasaair: ImageVector
    get() {
        if (_Akasaair != null) {
            return _Akasaair!!
        }
        _Akasaair = ImageVector.Builder(
            name = "Akasaair",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.7315f, 1.8005f)
                curveToRelative(-2.297f, 0f, -3.2705f, 0.731f, -4.165f, 2.3824f)
                lineToRelative(-0.6291f, 1.1158f)
                arcToRelative(3.2264f, 3.2264f, 0f, false, false, -0.5293f, 1.4828f)
                curveToRelative(0.026f, 0.4297f, 0.1655f, 0.8441f, 0.4064f, 1.201f)
                lineToRelative(5.0022f, 8.9444f)
                curveToRelative(1.789f, 3.1968f, 4.0007f, 4.9858f, 8.7642f, 4.9858f)
                curveToRelative(0.4075f, 0f, 0.508f, -0.2434f, 0.344f, -0.5292f)
                lineTo(17.4367f, 9.793f)
                curveTo(16.14f, 7.4536f, 15.69f, 5.7656f, 15.69f, 4.5483f)
                arcToRelative(3.5322f, 3.5322f, 0f, false, true, 0.8143f, -2.425f)
                curveToRelative(0.1218f, -0.1376f, 0.101f, -0.3228f, -0.1425f, -0.3228f)
                close()
                moveTo(7.8123f, 8.8558f)
                curveToRelative(-0.1218f, 0f, -0.201f, 0.084f, -0.3228f, 0.285f)
                lineTo(0.0787f, 21.7113f)
                arcToRelative(0.3929f, 0.3929f, 0f, false, false, -0.0786f, 0.2441f)
                curveToRelative(0f, 0.2435f, 0.386f, 0.2442f, 0.4866f, 0.2442f)
                curveToRelative(5.335f, 0f, 9.041f, -3.2553f, 9.041f, -7.9712f)
                arcToRelative(10.0555f, 10.0555f, 0f, false, false, -1.409f, -5.107f)
                curveToRelative(-0.1006f, -0.1589f, -0.1847f, -0.2655f, -0.3064f, -0.2655f)
                close()
            }
        }.build()
        return _Akasaair!!
    }

@Suppress("ObjectPropertyName")
private var _Akasaair: ImageVector? = null
