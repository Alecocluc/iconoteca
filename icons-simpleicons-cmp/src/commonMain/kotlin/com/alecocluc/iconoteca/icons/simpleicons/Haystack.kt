package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Haystack: ImageVector
    get() {
        if (_Haystack != null) {
            return _Haystack!!
        }
        _Haystack = ImageVector.Builder(
            name = "Haystack",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.0084f, 0f)
                curveTo(0.8992f, 0f, 0f, 0.8992f, 0f, 2.0084f)
                verticalLineToRelative(19.9832f)
                curveTo(0f, 23.1006f, 0.8992f, 24f, 2.0084f, 24f)
                horizontalLineToRelative(19.9832f)
                curveTo(23.1006f, 24f, 24f, 23.1007f, 24f, 21.9916f)
                verticalLineTo(2.0084f)
                curveTo(24f, 0.8992f, 23.1007f, 0f, 21.9916f, 0f)
                close()
                moveToRelative(9.9624f, 3.84f)
                curveToRelative(3.4303f, 0f, 6.2108f, 2.7626f, 6.2108f, 6.1709f)
                verticalLineToRelative(6.4875f)
                arcToRelative(0.2688f, 0.2688f, 0f, false, true, -0.2697f, 0.2681f)
                curveToRelative(-1.3425f, 0f, -2.4306f, -1.0811f, -2.4306f, -2.415f)
                verticalLineToRelative(-4.3409f)
                curveToRelative(0f, -1.9265f, -1.572f, -3.488f, -3.5105f, -3.488f)
                reflectiveCurveToRelative(-3.424f, 1.562f, -3.424f, 3.488f)
                verticalLineToRelative(1.608f)
                arcToRelative(0.2633f, 0.2633f, 0f, false, false, 0.259f, 0.2681f)
                horizontalLineToRelative(1.5394f)
                arcToRelative(0.2693f, 0.2693f, 0f, false, false, 0.2753f, -0.263f)
                verticalLineTo(9.9453f)
                curveToRelative(0f, -0.7412f, 0.6044f, -1.3414f, 1.3503f, -1.3414f)
                reflectiveCurveToRelative(1.3502f, 0.6002f, 1.3502f, 1.3414f)
                verticalLineTo(20.029f)
                arcToRelative(0.2747f, 0.2747f, 0f, false, true, -0.2807f, 0.2682f)
                curveToRelative(-1.3362f, 0f, -2.4198f, -1.0766f, -2.4198f, -2.4043f)
                verticalLineToRelative(-3.2307f)
                arcToRelative(0.2747f, 0.2747f, 0f, false, false, -0.2753f, -0.268f)
                horizontalLineTo(8.8114f)
                arcToRelative(0.2637f, 0.2637f, 0f, false, false, -0.2646f, 0.263f)
                verticalLineToRelative(1.0789f)
                curveToRelative(0f, 1.3338f, -1.1746f, 2.4152f, -2.517f, 2.4152f)
                arcToRelative(0.2688f, 0.2688f, 0f, false, true, -0.2698f, -0.268f)
                verticalLineToRelative(-7.8724f)
                curveToRelative(0f, -3.4083f, 2.7805f, -6.1709f, 6.2108f, -6.1709f)
                close()
            }
        }.build()
        return _Haystack!!
    }

@Suppress("ObjectPropertyName")
private var _Haystack: ImageVector? = null
