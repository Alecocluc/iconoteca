package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Transportforireland: ImageVector
    get() {
        if (_Transportforireland != null) {
            return _Transportforireland!!
        }
        _Transportforireland = ImageVector.Builder(
            name = "Transportforireland",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 6.62f, 5.38f, 12f, 12f, 12f)
                horizontalLineToRelative(12f)
                verticalLineTo(11.978f)
                horizontalLineToRelative(-0.022f)
                curveToRelative(0f, -6.62f, -5.38f, -11.978f, -12f, -11.978f)
                close()
                moveToRelative(3.376f, 8.145f)
                horizontalLineToRelative(6.337f)
                verticalLineToRelative(1.546f)
                horizontalLineToRelative(-2.33f)
                verticalLineToRelative(6.12f)
                horizontalLineTo(5.706f)
                verticalLineToRelative(-6.12f)
                horizontalLineToRelative(-2.33f)
                close()
                moveToRelative(8.014f, 0f)
                horizontalLineToRelative(5.837f)
                verticalLineTo(9.67f)
                horizontalLineToRelative(-4.138f)
                verticalLineToRelative(1.633f)
                horizontalLineToRelative(3.659f)
                verticalLineToRelative(1.546f)
                horizontalLineToRelative(-3.659f)
                verticalLineToRelative(2.962f)
                horizontalLineTo(11.39f)
                close()
                moveToRelative(7.535f, 0f)
                horizontalLineToRelative(1.678f)
                verticalLineToRelative(7.666f)
                horizontalLineToRelative(-1.678f)
                close()
            }
        }.build()
        return _Transportforireland!!
    }

@Suppress("ObjectPropertyName")
private var _Transportforireland: ImageVector? = null
