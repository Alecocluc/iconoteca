package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Shenzhenmetro: ImageVector
    get() {
        if (_Shenzhenmetro != null) {
            return _Shenzhenmetro!!
        }
        _Shenzhenmetro = ImageVector.Builder(
            name = "Shenzhenmetro",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0.27f, 0f)
                verticalLineToRelative(0.155f)
                curveToRelative(0f, 4.69f, 3.033f, 8.751f, 7.331f, 10.434f)
                verticalLineToRelative(2.736f)
                curveTo(3.303f, 14.99f, 0.271f, 19.019f, 0.271f, 23.768f)
                verticalLineTo(24f)
                horizontalLineTo(4.36f)
                verticalLineToRelative(-0.232f)
                curveToRelative(0f, -2.459f, 1.278f, -4.623f, 3.24f, -5.934f)
                verticalLineTo(24f)
                horizontalLineToRelative(3.165f)
                verticalLineToRelative(-7.384f)
                curveToRelative(0.408f, -0.065f, 0.82f, -0.098f, 1.234f, -0.1f)
                curveToRelative(0.423f, 0f, 0.834f, 0.038f, 1.235f, 0.1f)
                verticalLineTo(24f)
                horizontalLineToRelative(3.165f)
                verticalLineToRelative(-6.148f)
                curveToRelative(1.925f, 1.313f, 3.163f, 3.469f, 3.163f, 5.916f)
                verticalLineTo(24f)
                horizontalLineToRelative(4.168f)
                verticalLineToRelative(-0.232f)
                curveToRelative(0f, -4.691f, -3.033f, -8.751f, -7.331f, -10.434f)
                verticalLineTo(10.6f)
                curveToRelative(4.298f, -1.665f, 7.33f, -5.696f, 7.33f, -10.446f)
                verticalLineTo(0.001f)
                horizontalLineToRelative(-4.09f)
                verticalLineToRelative(0.154f)
                curveToRelative(0f, 2.458f, -1.277f, 4.622f, -3.24f, 5.934f)
                verticalLineTo(0f)
                horizontalLineToRelative(-3.165f)
                verticalLineToRelative(7.305f)
                curveToRelative(-0.408f, 0.066f, -0.821f, 0.1f, -1.235f, 0.103f)
                arcToRelative(8.11f, 8.11f, 0f, false, true, -1.234f, -0.103f)
                verticalLineTo(0.001f)
                horizontalLineTo(7.6f)
                verticalLineTo(6.07f)
                curveTo(5.675f, 4.757f, 4.438f, 2.602f, 4.438f, 0.154f)
                verticalLineTo(0.001f)
                close()
                moveToRelative(10.495f, 11.358f)
                curveToRelative(0.82f, 0.084f, 1.648f, 0.084f, 2.469f, 0.001f)
                verticalLineToRelative(1.205f)
                arcToRelative(12.236f, 12.236f, 0f, false, false, -2.47f, 0f)
                close()
            }
        }.build()
        return _Shenzhenmetro!!
    }

@Suppress("ObjectPropertyName")
private var _Shenzhenmetro: ImageVector? = null
