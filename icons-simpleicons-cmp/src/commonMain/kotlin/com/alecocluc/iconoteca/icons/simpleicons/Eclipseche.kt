package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Eclipseche: ImageVector
    get() {
        if (_Eclipseche != null) {
            return _Eclipseche!!
        }
        _Eclipseche = ImageVector.Builder(
            name = "Eclipseche",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                lineTo(1.604f, 6.021f)
                verticalLineToRelative(7.452f)
                lineTo(12f, 7.494f)
                lineToRelative(3.941f, 2.254f)
                lineToRelative(6.455f, -3.727f)
                close()
                moveToRelative(10.396f, 10.527f)
                lineTo(12f, 16.506f)
                lineToRelative(-7.334f, -4.217f)
                lineToRelative(-3.062f, 1.76f)
                verticalLineToRelative(3.93f)
                lineTo(12f, 24f)
                lineToRelative(10.396f, -6.021f)
                close()
            }
        }.build()
        return _Eclipseche!!
    }

@Suppress("ObjectPropertyName")
private var _Eclipseche: ImageVector? = null
