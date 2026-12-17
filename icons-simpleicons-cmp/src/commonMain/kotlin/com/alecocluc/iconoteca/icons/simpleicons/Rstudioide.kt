package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Rstudioide: ImageVector
    get() {
        if (_Rstudioide != null) {
            return _Rstudioide!!
        }
        _Rstudioide = ImageVector.Builder(
            name = "Rstudioide",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.178f, 0.002f)
                arcToRelative(12.002f, 12.002f, 0f, false, false, -8.662f, 3.515f)
                arcToRelative(12.002f, 12.002f, 0f, false, false, 0f, 16.97f)
                arcToRelative(12.002f, 12.002f, 0f, false, false, 16.97f, 0f)
                arcToRelative(12.002f, 12.002f, 0f, false, false, 0f, -16.97f)
                arcTo(12.002f, 12.002f, 0f, false, false, 12.179f, 0.002f)
                close()
                moveTo(7.77f, 5.995f)
                curveToRelative(0.562f, 0.128f, 1.05f, 0.217f, 1.663f, 0.217f)
                curveToRelative(0.921f, 0f, 1.863f, -0.217f, 2.786f, -0.217f)
                curveToRelative(1.79f, 0f, 3.45f, 0.814f, 3.45f, 2.8f)
                curveToRelative(0f, 1.54f, -0.921f, 2.517f, -2.35f, 2.93f)
                lineToRelative(2.788f, 4.107f)
                horizontalLineToRelative(1.301f)
                verticalLineToRelative(1.01f)
                horizontalLineToRelative(-1.986f)
                lineToRelative(-3.293f, -4.934f)
                horizontalLineToRelative(-1.757f)
                verticalLineToRelative(3.924f)
                horizontalLineToRelative(1.718f)
                verticalLineToRelative(1.01f)
                horizontalLineTo(7.77f)
                verticalLineToRelative(-1.01f)
                horizontalLineToRelative(1.483f)
                verticalLineTo(7.134f)
                lineTo(7.77f, 6.951f)
                verticalLineToRelative(-0.957f)
                close()
                moveToRelative(4.466f, 1.012f)
                curveToRelative(-0.596f, 0f, -1.213f, 0.053f, -1.864f, 0.127f)
                verticalLineToRelative(3.798f)
                lineToRelative(0.941f, 0.02f)
                curveToRelative(2.298f, 0.034f, 3.183f, -0.85f, 3.183f, -2.026f)
                curveToRelative(0f, -1.376f, -0.997f, -1.919f, -2.26f, -1.919f)
                close()
            }
        }.build()
        return _Rstudioide!!
    }

@Suppress("ObjectPropertyName")
private var _Rstudioide: ImageVector? = null
