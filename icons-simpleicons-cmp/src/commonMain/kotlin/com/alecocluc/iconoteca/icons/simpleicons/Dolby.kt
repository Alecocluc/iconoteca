package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Dolby: ImageVector
    get() {
        if (_Dolby != null) {
            return _Dolby!!
        }
        _Dolby = ImageVector.Builder(
            name = "Dolby",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 3.564f)
                verticalLineToRelative(16.872f)
                horizontalLineToRelative(2.488f)
                curveToRelative(4.648f, 0f, 8.438f, -3.788f, 8.438f, -8.436f)
                reflectiveCurveToRelative(-3.79f, -8.436f, -8.438f, -8.436f)
                horizontalLineTo(0f)
                close()
                moveToRelative(21.512f, 0f)
                curveToRelative(-4.648f, 0f, -8.438f, 3.788f, -8.438f, 8.436f)
                reflectiveCurveToRelative(3.79f, 8.436f, 8.438f, 8.436f)
                horizontalLineTo(24f)
                verticalLineTo(3.564f)
                horizontalLineToRelative(-2.488f)
                close()
            }
        }.build()
        return _Dolby!!
    }

@Suppress("ObjectPropertyName")
private var _Dolby: ImageVector? = null
