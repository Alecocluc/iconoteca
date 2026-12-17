package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Convertio: ImageVector
    get() {
        if (_Convertio != null) {
            return _Convertio!!
        }
        _Convertio = ImageVector.Builder(
            name = "Convertio",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0.037f)
                curveTo(5.373f, 0.037f, 0f, 5.394f, 0f, 12f)
                curveToRelative(0f, 6.606f, 5.373f, 11.963f, 12f, 11.963f)
                curveToRelative(6.628f, 0f, 12f, -5.357f, 12f, -11.963f)
                curveTo(24f, 5.394f, 18.627f, 0.037f, 12f, 0.037f)
                close()
                moveToRelative(-0.541f, 4.8f)
                curveToRelative(1.91f, -0.13f, 3.876f, 0.395f, 5.432f, 1.934f)
                curveToRelative(1.426f, 1.437f, 2.51f, 3.44f, 2.488f, 5.317f)
                horizontalLineToRelative(2.133f)
                lineToRelative(-4.444f, 4.963f)
                lineToRelative(-4.445f, -4.963f)
                horizontalLineToRelative(2.313f)
                curveToRelative(-0.001f, -1.724f, -0.427f, -2.742f, -1.78f, -4.076f)
                curveToRelative(-1.325f, -1.336f, -2.667f, -2.11f, -4.978f, -2.303f)
                arcToRelative(9.245f, 9.245f, 0f, false, true, 3.281f, -0.871f)
                close()
                moveTo(6.934f, 6.95f)
                lineToRelative(4.445f, 4.963f)
                horizontalLineTo(9.066f)
                curveToRelative(0f, 1.724f, 0.426f, 2.742f, 1.778f, 4.076f)
                curveToRelative(1.326f, 1.336f, 2.667f, 2.112f, 4.978f, 2.305f)
                curveToRelative(-2.684f, 1.268f, -6.22f, 1.398f, -8.71f, -1.064f)
                curveToRelative(-1.427f, -1.437f, -2.512f, -3.44f, -2.489f, -5.317f)
                horizontalLineTo(2.488f)
                lineTo(6.934f, 6.95f)
                close()
            }
        }.build()
        return _Convertio!!
    }

@Suppress("ObjectPropertyName")
private var _Convertio: ImageVector? = null
