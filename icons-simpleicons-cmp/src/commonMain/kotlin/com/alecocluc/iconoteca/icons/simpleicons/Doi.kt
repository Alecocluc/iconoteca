package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Doi: ImageVector
    get() {
        if (_Doi != null) {
            return _Doi!!
        }
        _Doi = ImageVector.Builder(
            name = "Doi",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 12f)
                curveToRelative(0f, 6.633f, -5.367f, 12f, -12f, 12f)
                reflectiveCurveTo(0f, 18.633f, 0f, 12f)
                reflectiveCurveTo(5.367f, 0f, 12f, 0f)
                reflectiveCurveToRelative(12f, 5.367f, 12f, 12f)
                close()
                moveTo(7.588f, 6.097f)
                verticalLineToRelative(4.471f)
                curveToRelative(-0.663f, -0.925f, -1.403f, -1.373f, -2.406f, -1.373f)
                curveToRelative(-2.046f, 0f, -3.244f, 1.441f, -3.244f, 3.847f)
                curveToRelative(0f, 2.357f, 1.325f, 3.848f, 3.166f, 3.848f)
                curveToRelative(1.12f, 0f, 1.88f, -0.4f, 2.445f, -1.325f)
                lineToRelative(-0.039f, 1.042f)
                horizontalLineToRelative(2.045f)
                verticalLineTo(6.097f)
                close()
                moveToRelative(-1.763f, 8.942f)
                curveToRelative(-1.12f, 0f, -1.802f, -0.76f, -1.802f, -2.045f)
                curveToRelative(0f, -1.325f, 0.682f, -2.085f, 1.802f, -2.085f)
                curveToRelative(1.081f, 0f, 1.802f, 0.76f, 1.802f, 2.085f)
                curveToRelative(0f, 1.285f, -0.672f, 2.045f, -1.802f, 2.045f)
                close()
                moveToRelative(12.253f, -1.948f)
                curveToRelative(0f, -2.172f, -1.578f, -3.789f, -3.906f, -3.789f)
                curveToRelative(-2.328f, 0f, -3.945f, 1.695f, -3.945f, 3.789f)
                curveToRelative(0f, 2.133f, 1.578f, 3.789f, 3.945f, 3.789f)
                curveToRelative(2.289f, 0f, 3.906f, -1.656f, 3.906f, -3.789f)
                close()
                moveToRelative(-2.094f, -0.01f)
                curveToRelative(0f, 1.14f, -0.711f, 1.89f, -1.851f, 1.89f)
                curveToRelative(-1.139f, 0f, -1.851f, -0.75f, -1.851f, -1.89f)
                curveToRelative(0f, -1.139f, 0.712f, -1.89f, 1.851f, -1.89f)
                curveToRelative(1.149f, 0f, 1.861f, 0.751f, 1.851f, 1.89f)
                close()
                moveToRelative(2.6f, -5.795f)
                curveToRelative(0f, 0.633f, 0.517f, 1.227f, 1.189f, 1.227f)
                curveToRelative(0.633f, 0f, 1.188f, -0.555f, 1.188f, -1.227f)
                arcToRelative(1.17f, 1.17f, 0f, false, false, -1.188f, -1.189f)
                curveToRelative(-0.672f, 0f, -1.179f, 0.556f, -1.189f, 1.189f)
                close()
                moveToRelative(0.166f, 9.341f)
                horizontalLineToRelative(2.055f)
                verticalLineTo(9.604f)
                horizontalLineTo(18.75f)
                close()
            }
        }.build()
        return _Doi!!
    }

@Suppress("ObjectPropertyName")
private var _Doi: ImageVector? = null
