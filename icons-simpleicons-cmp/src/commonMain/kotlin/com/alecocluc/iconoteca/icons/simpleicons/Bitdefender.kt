package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Bitdefender: ImageVector
    get() {
        if (_Bitdefender != null) {
            return _Bitdefender!!
        }
        _Bitdefender = ImageVector.Builder(
            name = "Bitdefender",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.685f, 0f)
                verticalLineToRelative(0.357f)
                lineToRelative(1.232f, 1.046f)
                curveToRelative(1.477f, 1.204f, 1.67f, 1.439f, 1.67f, 2.526f)
                verticalLineTo(24f)
                horizontalLineToRelative(8.646f)
                curveToRelative(4.537f, 0f, 9.083f, -1.629f, 9.083f, -6.849f)
                curveToRelative(0f, -3.082f, -2.174f, -5.458f, -5.186f, -5.797f)
                verticalLineToRelative(-0.067f)
                curveToRelative(2.475f, -0.745f, 4.169f, -2.54f, 4.169f, -5.253f)
                curveToRelative(0f, -4.372f, -3.73f, -6.032f, -7.349f, -6.032f)
                lineTo(1.686f, 0f)
                close()
                moveToRelative(7.176f, 3.664f)
                horizontalLineToRelative(3.524f)
                curveToRelative(2.383f, 0f, 3.121f, 0.327f, 3.844f, 1.013f)
                curveToRelative(0.548f, 0.521f, 0.799f, 1.237f, 0.801f, 2.07f)
                curveToRelative(0f, 0.775f, -0.267f, 1.466f, -0.831f, 2.004f)
                curveToRelative(-0.705f, 0.676f, -1.674f, 1.011f, -3.443f, 1.011f)
                horizontalLineTo(8.862f)
                verticalLineTo(3.664f)
                close()
                moveToRelative(0f, 9.758f)
                horizontalLineToRelative(4.099f)
                curveToRelative(3.456f, 0f, 5.085f, 0.881f, 5.085f, 3.39f)
                curveToRelative(0f, 3.153f, -3.055f, 3.526f, -5.256f, 3.526f)
                horizontalLineTo(8.86f)
                verticalLineToRelative(-6.916f)
                close()
            }
        }.build()
        return _Bitdefender!!
    }

@Suppress("ObjectPropertyName")
private var _Bitdefender: ImageVector? = null
