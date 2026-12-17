package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Sunrise: ImageVector
    get() {
        if (_Sunrise != null) {
            return _Sunrise!!
        }
        _Sunrise = ImageVector.Builder(
            name = "Sunrise",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.0011f, 0f)
                arcTo(12f, 12f, 0f, true, false, 24f, 11.9989f)
                arcTo(12.0114f, 12.0114f, 0f, false, false, 12.0012f, 0f)
                moveToRelative(0f, 2.4639f)
                arcToRelative(9.53f, 9.53f, 0f, false, true, 9.5134f, 8.8891f)
                arcToRelative(9.53f, 9.53f, 0f, false, true, -0.8622f, 4.6487f)
                horizontalLineTo(3.349f)
                arcToRelative(9.53f, 9.53f, 0f, false, true, 0.6162f, -9.14f)
                arcToRelative(9.53f, 9.53f, 0f, false, true, 8.036f, -4.398f)
            }
        }.build()
        return _Sunrise!!
    }

@Suppress("ObjectPropertyName")
private var _Sunrise: ImageVector? = null
