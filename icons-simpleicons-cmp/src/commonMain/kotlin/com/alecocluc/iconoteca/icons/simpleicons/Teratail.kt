package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Teratail: ImageVector
    get() {
        if (_Teratail != null) {
            return _Teratail!!
        }
        _Teratail = ImageVector.Builder(
            name = "Teratail",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.81f, 0.968f)
                horizontalLineToRelative(4.375f)
                lineTo(24f, 23.032f)
                horizontalLineToRelative(-5.107f)
                lineTo(12.121f, 6.605f)
                horizontalLineToRelative(-0.198f)
                lineTo(5.148f, 23.03f)
                horizontalLineTo(0f)
                close()
            }
        }.build()
        return _Teratail!!
    }

@Suppress("ObjectPropertyName")
private var _Teratail: ImageVector? = null
