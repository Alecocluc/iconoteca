package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Snowpack: ImageVector
    get() {
        if (_Snowpack != null) {
            return _Snowpack!!
        }
        _Snowpack = ImageVector.Builder(
            name = "Snowpack",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.8094f, 19.7512f)
                lineToRelative(-10.8f, -16.7999f)
                arcToRelative(1.2002f, 1.2002f, 0f, false, false, -2.0189f, 0f)
                lineTo(0.1906f, 19.7512f)
                arcToRelative(1.2f, 1.2f, 0f, false, false, -0.0439f, 1.224f)
                arcToRelative(1.2002f, 1.2002f, 0f, false, false, 1.0534f, 0.6247f)
                horizontalLineTo(22.8f)
                curveToRelative(0.4391f, 0f, 0.843f, -0.2396f, 1.0534f, -0.6251f)
                arcToRelative(1.1994f, 1.1994f, 0f, false, false, -0.044f, -1.2236f)
                close()
                moveTo(12f, 5.8193f)
                lineTo(15.202f, 10.8f)
                horizontalLineTo(12f)
                lineToRelative(-2.4f, 2.4f)
                lineToRelative(-1.4272f, -1.4272f)
                close()
            }
        }.build()
        return _Snowpack!!
    }

@Suppress("ObjectPropertyName")
private var _Snowpack: ImageVector? = null
