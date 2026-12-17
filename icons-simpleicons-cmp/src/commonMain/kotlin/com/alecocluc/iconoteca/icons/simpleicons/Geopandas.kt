package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Geopandas: ImageVector
    get() {
        if (_Geopandas != null) {
            return _Geopandas!!
        }
        _Geopandas = ImageVector.Builder(
            name = "Geopandas",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.0043f, 0f)
                curveTo(5.3911f, 0f, 0f, 5.3805f, 0f, 12f)
                curveToRelative(0f, 6.6108f, 5.3825f, 12f, 12.0043f, 12f)
                curveTo(18.6263f, 24f, 24f, 18.6108f, 24f, 12f)
                curveToRelative(0f, -6.6195f, -5.3824f, -12f, -11.9957f, -12f)
                close()
                moveToRelative(9.8288f, 12f)
                arcToRelative(9.7343f, 9.7343f, 0f, false, true, -0.8234f, 3.925f)
                verticalLineToRelative(-7.85f)
                curveToRelative(0.5288f, 1.1958f, 0.8235f, 2.53f, 0.8235f, 3.925f)
                close()
                moveToRelative(-4.0996f, 7.9798f)
                verticalLineToRelative(-1.8715f)
                horizontalLineToRelative(-2.0889f)
                verticalLineToRelative(3.0152f)
                arcToRelative(9.7946f, 9.7946f, 0f, false, true, -3.6403f, 0.7018f)
                curveToRelative(-0.3033f, 0f, -0.6067f, -0.0173f, -0.91f, -0.0433f)
                verticalLineTo(9.1928f)
                horizontalLineTo(9.0054f)
                verticalLineToRelative(12.1646f)
                curveToRelative(-3.961f, -1.2736f, -6.8385f, -4.9906f, -6.8385f, -9.366f)
                curveToRelative(0f, -5.4239f, 4.4117f, -9.834f, 9.8374f, -9.834f)
                curveToRelative(2.6956f, 0f, 5.1485f, 1.0917f, 6.9253f, 2.8592f)
                verticalLineToRelative(13.8888f)
                horizontalLineToRelative(0.0607f)
                curveToRelative(-0.39f, 0.3986f, -0.8148f, 0.7538f, -1.2568f, 1.0744f)
                close()
                moveTo(15.6446f, 9.2014f)
                horizontalLineToRelative(2.0889f)
                verticalLineToRelative(4.3322f)
                horizontalLineToRelative(-2.0889f)
                close()
                moveToRelative(-3.2849f, 5.3372f)
                horizontalLineToRelative(2.0888f)
                verticalLineToRelative(4.3322f)
                horizontalLineToRelative(-2.0888f)
                close()
                moveToRelative(0f, -8.9068f)
                horizontalLineToRelative(2.0888f)
                verticalLineToRelative(4.3321f)
                horizontalLineToRelative(-2.0888f)
                close()
                moveToRelative(3.285f, 9.1668f)
                horizontalLineToRelative(2.0888f)
                verticalLineToRelative(2.0447f)
                horizontalLineToRelative(-2.0889f)
                close()
                moveToRelative(-3.285f, -3.5697f)
                horizontalLineToRelative(2.0888f)
                verticalLineToRelative(2.0448f)
                horizontalLineToRelative(-2.0888f)
                close()
            }
        }.build()
        return _Geopandas!!
    }

@Suppress("ObjectPropertyName")
private var _Geopandas: ImageVector? = null
