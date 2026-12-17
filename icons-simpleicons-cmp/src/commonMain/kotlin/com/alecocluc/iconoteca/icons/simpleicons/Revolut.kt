package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Revolut: ImageVector
    get() {
        if (_Revolut != null) {
            return _Revolut!!
        }
        _Revolut = ImageVector.Builder(
            name = "Revolut",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.9133f, 6.9566f)
                curveTo(20.9133f, 3.1208f, 17.7898f, 0f, 13.9503f, 0f)
                horizontalLineTo(2.424f)
                verticalLineToRelative(3.8605f)
                horizontalLineToRelative(10.9782f)
                curveToRelative(1.7376f, 0f, 3.177f, 1.3651f, 3.2087f, 3.043f)
                curveToRelative(0.016f, 0.84f, -0.2994f, 1.633f, -0.8878f, 2.2324f)
                curveToRelative(-0.5886f, 0.5998f, -1.375f, 0.9303f, -2.2144f, 0.9303f)
                horizontalLineTo(9.2322f)
                arcToRelative(0.2756f, 0.2756f, 0f, false, false, -0.2755f, 0.2752f)
                verticalLineToRelative(3.431f)
                curveToRelative(0f, 0.0585f, 0.018f, 0.1142f, 0.052f, 0.1612f)
                lineTo(16.2646f, 24f)
                horizontalLineToRelative(5.3114f)
                lineToRelative(-7.2727f, -10.094f)
                curveToRelative(3.6625f, -0.1838f, 6.61f, -3.2612f, 6.61f, -6.9494f)
                close()
                moveTo(6.8943f, 5.9229f)
                horizontalLineTo(2.424f)
                verticalLineTo(24f)
                horizontalLineToRelative(4.4704f)
                close()
            }
        }.build()
        return _Revolut!!
    }

@Suppress("ObjectPropertyName")
private var _Revolut: ImageVector? = null
