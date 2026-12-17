package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Nebula: ImageVector
    get() {
        if (_Nebula != null) {
            return _Nebula!!
        }
        _Nebula = ImageVector.Builder(
            name = "Nebula",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.417f, 9.307f)
                lineTo(0f, 14.693f)
                horizontalLineToRelative(9.167f)
                lineTo(12f, 23.413f)
                lineToRelative(2.833f, -8.72f)
                horizontalLineTo(24f)
                reflectiveCurveToRelative(-3.915f, -2.84f, -7.417f, -5.386f)
                lineToRelative(2.834f, -8.72f)
                lineTo(12f, 5.976f)
                curveTo(8.499f, 3.438f, 4.583f, 0.588f, 4.583f, 0.588f)
                close()
            }
        }.build()
        return _Nebula!!
    }

@Suppress("ObjectPropertyName")
private var _Nebula: ImageVector? = null
