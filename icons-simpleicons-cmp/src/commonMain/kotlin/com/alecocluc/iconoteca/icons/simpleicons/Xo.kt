package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Xo: ImageVector
    get() {
        if (_Xo != null) {
            return _Xo!!
        }
        _Xo = ImageVector.Builder(
            name = "Xo",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(1.629f, 5.698f)
                lineToRelative(4.275f, 5.367f)
                lineToRelative(4.274f, -5.367f)
                horizontalLineToRelative(1.613f)
                lineToRelative(-5.089f, 6.384f)
                lineToRelative(4.958f, 6.219f)
                horizontalLineToRelative(-1.613f)
                lineTo(5.903f, 13.1f)
                lineToRelative(-4.142f, 5.201f)
                horizontalLineTo(0.131f)
                lineToRelative(4.957f, -6.219f)
                lineTo(0f, 5.698f)
                horizontalLineToRelative(1.629f)
                close()
                moveToRelative(16.48f, -0.082f)
                curveTo(21.423f, 5.616f, 24f, 8.632f, 24f, 12f)
                curveToRelative(0f, 3.425f, -2.613f, 6.331f, -5.883f, 6.383f)
                curveToRelative(-3.301f, -0.1f, -5.804f, -2.878f, -5.911f, -6.164f)
                lineTo(12.202f, 12f)
                curveToRelative(0f, -3.436f, 2.637f, -6.384f, 5.907f, -6.384f)
                close()
                moveToRelative(0f, 1.268f)
                curveToRelative(-2.59f, 0f, -4.639f, 2.4f, -4.639f, 5.116f)
                curveToRelative(0.078f, 2.736f, 1.983f, 4.996f, 4.444f, 5.111f)
                lineToRelative(0.195f, 0.004f)
                curveToRelative(2.583f, 0f, 4.623f, -2.406f, 4.623f, -5.115f)
                curveToRelative(0f, -2.752f, -2.086f, -5.116f, -4.623f, -5.116f)
                close()
                moveToRelative(0.944f, 3.71f)
                curveToRelative(0.507f, 0f, 1.1f, 0.662f, 0.702f, 1.473f)
                curveToRelative(-0.297f, 0.605f, -1.373f, 1.192f, -1.609f, 1.315f)
                lineToRelative(-0.045f, 0.024f)
                reflectiveCurveToRelative(-1.32f, -0.658f, -1.655f, -1.339f)
                curveToRelative(-0.397f, -0.811f, 0.196f, -1.473f, 0.703f, -1.473f)
                curveToRelative(0.56f, 0f, 0.952f, 0.535f, 0.952f, 0.535f)
                reflectiveCurveToRelative(0.391f, -0.535f, 0.952f, -0.535f)
                close()
            }
        }.build()
        return _Xo!!
    }

@Suppress("ObjectPropertyName")
private var _Xo: ImageVector? = null
