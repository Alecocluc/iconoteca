package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Vectorlogozone: ImageVector
    get() {
        if (_Vectorlogozone != null) {
            return _Vectorlogozone!!
        }
        _Vectorlogozone = ImageVector.Builder(
            name = "Vectorlogozone",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.458f, 0f)
                lineToRelative(-5.311f, 2.024f)
                lineToRelative(1.989f, 0.534f)
                lineToRelative(-4.847f, 16.085f)
                lineToRelative(-4.867f, -16.25f)
                horizontalLineTo(1.48f)
                lineTo(8.974f, 24f)
                horizontalLineToRelative(4.645f)
                lineToRelative(7.043f, -20.226f)
                lineToRelative(1.858f, 0.499f)
                close()
            }
        }.build()
        return _Vectorlogozone!!
    }

@Suppress("ObjectPropertyName")
private var _Vectorlogozone: ImageVector? = null
