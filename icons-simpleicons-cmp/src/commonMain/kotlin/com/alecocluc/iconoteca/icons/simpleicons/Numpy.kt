package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Numpy: ImageVector
    get() {
        if (_Numpy != null) {
            return _Numpy!!
        }
        _Numpy = ImageVector.Builder(
            name = "Numpy",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.315f, 4.876f)
                lineTo(6.3048f, 2.8517f)
                lineToRelative(-4.401f, 2.1965f)
                lineToRelative(4.1186f, 2.0683f)
                close()
                moveToRelative(1.8381f, 0.9277f)
                lineToRelative(4.2045f, 2.1223f)
                lineToRelative(-4.3622f, 2.1906f)
                lineToRelative(-4.125f, -2.0718f)
                close()
                moveToRelative(5.6153f, -2.9213f)
                lineToRelative(4.3193f, 2.1658f)
                lineToRelative(-3.863f, 1.9402f)
                lineToRelative(-4.2131f, -2.1252f)
                close()
                moveToRelative(-1.859f, -0.9329f)
                lineTo(12.021f, 0f)
                lineTo(8.1742f, 1.9193f)
                lineToRelative(4.0068f, 2.0208f)
                close()
                moveToRelative(-3.0401f, 16.7443f)
                verticalLineTo(24f)
                lineToRelative(4.7107f, -2.3507f)
                lineToRelative(-0.0053f, -5.3085f)
                close()
                moveToRelative(4.7037f, -4.2057f)
                lineToRelative(-0.0052f, -5.2528f)
                lineToRelative(-4.6985f, 2.3356f)
                verticalLineToRelative(5.2546f)
                close()
                moveToRelative(5.6553f, -0.9845f)
                verticalLineToRelative(5.327f)
                lineToRelative(-4.0178f, 2.0052f)
                lineToRelative(-0.0029f, -5.3028f)
                close()
                moveToRelative(0f, -1.8626f)
                verticalLineTo(6.4214f)
                lineToRelative(-4.0253f, 2.001f)
                lineToRelative(0.0034f, 5.2633f)
                close()
                moveTo(11.2062f, 11.571f)
                lineTo(8.0333f, 9.9756f)
                verticalLineToRelative(6.895f)
                reflectiveCurveToRelative(-3.8804f, -8.2564f, -4.2399f, -8.998f)
                curveToRelative(-0.0463f, -0.0957f, -0.2371f, -0.2007f, -0.2858f, -0.2262f)
                curveTo(2.8118f, 7.2812f, 0.773f, 6.2485f, 0.773f, 6.2485f)
                verticalLineTo(18.43f)
                lineToRelative(2.8204f, 1.5076f)
                verticalLineToRelative(-6.3674f)
                reflectiveCurveToRelative(3.8392f, 7.3775f, 3.878f, 7.458f)
                curveToRelative(0.0389f, 0.0807f, 0.4245f, 0.8582f, 0.8362f, 1.1314f)
                curveToRelative(0.5485f, 0.363f, 2.8992f, 1.7766f, 2.8992f, 1.7766f)
                close()
            }
        }.build()
        return _Numpy!!
    }

@Suppress("ObjectPropertyName")
private var _Numpy: ImageVector? = null
