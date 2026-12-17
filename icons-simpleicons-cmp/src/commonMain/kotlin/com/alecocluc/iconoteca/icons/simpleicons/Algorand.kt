package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Algorand: ImageVector
    get() {
        if (_Algorand != null) {
            return _Algorand!!
        }
        _Algorand = ImageVector.Builder(
            name = "Algorand",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.874f, 0f)
                horizontalLineToRelative(3.673f)
                lineToRelative(1.61f, 5.963f)
                horizontalLineToRelative(3.789f)
                lineToRelative(-2.588f, 4.5f)
                lineToRelative(3.624f, 13.533f)
                horizontalLineToRelative(-3.757f)
                lineToRelative(-2.44f, -9.077f)
                lineToRelative(-5.247f, 9.079f)
                horizontalLineTo(8.345f)
                lineToRelative(8.107f, -14.051f)
                lineToRelative(-1.304f, -4.878f)
                lineTo(4.215f, 24f)
                horizontalLineTo(0.018f)
                close()
            }
        }.build()
        return _Algorand!!
    }

@Suppress("ObjectPropertyName")
private var _Algorand: ImageVector? = null
