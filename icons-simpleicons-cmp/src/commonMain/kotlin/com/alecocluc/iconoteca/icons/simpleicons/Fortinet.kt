package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Fortinet: ImageVector
    get() {
        if (_Fortinet != null) {
            return _Fortinet!!
        }
        _Fortinet = ImageVector.Builder(
            name = "Fortinet",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 9.785f)
                horizontalLineToRelative(6.788f)
                verticalLineToRelative(4.454f)
                horizontalLineTo(0f)
                close()
                moveToRelative(8.666f, -6.33f)
                horizontalLineToRelative(6.668f)
                verticalLineToRelative(4.453f)
                horizontalLineTo(8.666f)
                close()
                moveToRelative(0f, 12.637f)
                horizontalLineToRelative(6.668f)
                verticalLineToRelative(4.454f)
                horizontalLineTo(8.666f)
                close()
                moveToRelative(8.522f, -6.307f)
                horizontalLineTo(24f)
                verticalLineToRelative(4.454f)
                horizontalLineToRelative(-6.812f)
                close()
                moveTo(2.792f, 3.455f)
                curveTo(1.372f, 3.814f, 0.265f, 5.404f, 0f, 7.425f)
                verticalLineToRelative(0.506f)
                horizontalLineToRelative(6.788f)
                verticalLineTo(3.454f)
                close()
                moveTo(0f, 16.091f)
                verticalLineToRelative(0.554f)
                curveToRelative(0.24f, 1.926f, 1.276f, 3.466f, 2.624f, 3.9f)
                horizontalLineToRelative(4.188f)
                verticalLineToRelative(-4.454f)
                close()
                moveToRelative(24f, -8.184f)
                verticalLineToRelative(-0.506f)
                curveToRelative(-0.265f, -1.998f, -1.372f, -3.587f, -2.792f, -3.972f)
                horizontalLineToRelative(-4.02f)
                verticalLineToRelative(4.454f)
                horizontalLineTo(24f)
                close()
                moveTo(21.376f, 20.57f)
                curveToRelative(1.324f, -0.458f, 2.36f, -1.974f, 2.624f, -3.9f)
                verticalLineToRelative(-0.554f)
                horizontalLineToRelative(-6.812f)
                verticalLineToRelative(4.454f)
                close()
            }
        }.build()
        return _Fortinet!!
    }

@Suppress("ObjectPropertyName")
private var _Fortinet: ImageVector? = null
