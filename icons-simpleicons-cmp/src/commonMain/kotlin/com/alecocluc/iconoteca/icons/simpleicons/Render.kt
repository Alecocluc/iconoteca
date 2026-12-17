package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Render: ImageVector
    get() {
        if (_Render != null) {
            return _Render!!
        }
        _Render = ImageVector.Builder(
            name = "Render",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.263f, 0.007f)
                curveToRelative(-3.121f, -0.147f, -5.744f, 2.109f, -6.192f, 5.082f)
                curveToRelative(-0.018f, 0.138f, -0.045f, 0.272f, -0.067f, 0.405f)
                curveToRelative(-0.696f, 3.703f, -3.936f, 6.507f, -7.827f, 6.507f)
                curveToRelative(-1.388f, 0f, -2.691f, -0.356f, -3.825f, -0.979f)
                arcToRelative(0.2024f, 0.2024f, 0f, false, false, -0.302f, 0.178f)
                verticalLineTo(24f)
                horizontalLineTo(12f)
                verticalLineToRelative(-8.999f)
                curveToRelative(0f, -1.656f, 1.338f, -3f, 2.987f, -3f)
                horizontalLineToRelative(2.988f)
                curveToRelative(3.382f, 0f, 6.103f, -2.817f, 5.97f, -6.244f)
                curveToRelative(-0.12f, -3.084f, -2.61f, -5.603f, -5.682f, -5.75f)
            }
        }.build()
        return _Render!!
    }

@Suppress("ObjectPropertyName")
private var _Render: ImageVector? = null
