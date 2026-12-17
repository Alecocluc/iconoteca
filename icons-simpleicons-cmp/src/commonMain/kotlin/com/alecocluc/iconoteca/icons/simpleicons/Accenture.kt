package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Accenture: ImageVector
    get() {
        if (_Accenture != null) {
            return _Accenture!!
        }
        _Accenture = ImageVector.Builder(
            name = "Accenture",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(0.66f, 16.95f)
                lineToRelative(13.242f, -4.926f)
                lineTo(0.66f, 6.852f)
                verticalLineTo(0f)
                lineToRelative(22.68f, 9.132f)
                verticalLineToRelative(5.682f)
                lineTo(0.66f, 24f)
                close()
            }
        }.build()
        return _Accenture!!
    }

@Suppress("ObjectPropertyName")
private var _Accenture: ImageVector? = null
