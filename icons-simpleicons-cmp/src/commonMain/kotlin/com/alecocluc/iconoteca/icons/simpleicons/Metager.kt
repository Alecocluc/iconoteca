package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Metager: ImageVector
    get() {
        if (_Metager != null) {
            return _Metager!!
        }
        _Metager = ImageVector.Builder(
            name = "Metager",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.563f, 0f)
                verticalLineToRelative(6.92f)
                horizontalLineToRelative(2.083f)
                curveToRelative(0.818f, 0f, 1.227f, -0.434f, 1.227f, -1.289f)
                verticalLineTo(3.264f)
                horizontalLineToRelative(10.391f)
                curveToRelative(3.035f, 0f, 4.552f, 1.613f, 4.552f, 4.736f)
                verticalLineToRelative(2.575f)
                horizontalLineTo(4.873f)
                verticalLineToRelative(1.562f)
                curveToRelative(0f, 0.851f, -0.412f, 1.288f, -1.227f, 1.288f)
                horizontalLineTo(0.827f)
                verticalLineToRelative(4.23f)
                curveTo(0.827f, 21.885f, 2.942f, 24f, 7.218f, 24f)
                horizontalLineToRelative(8.46f)
                curveToRelative(4.965f, 0f, 7.494f, -2.575f, 7.494f, -7.678f)
                verticalLineTo(7.678f)
                curveTo(23.172f, 2.575f, 20.643f, 0f, 15.678f, 0f)
                close()
                moveToRelative(8.706f, 13.425f)
                horizontalLineToRelative(2.246f)
                curveToRelative(1.513f, 0f, 2.089f, 0.777f, 2.089f, 2.226f)
                verticalLineToRelative(3.389f)
                curveToRelative(0f, 1.15f, -0.577f, 1.747f, -1.705f, 1.747f)
                horizontalLineToRelative(-1.16f)
                curveToRelative(-0.976f, 0f, -1.47f, -0.578f, -1.47f, -1.726f)
                verticalLineToRelative(-5.636f)
            }
        }.build()
        return _Metager!!
    }

@Suppress("ObjectPropertyName")
private var _Metager: ImageVector? = null
