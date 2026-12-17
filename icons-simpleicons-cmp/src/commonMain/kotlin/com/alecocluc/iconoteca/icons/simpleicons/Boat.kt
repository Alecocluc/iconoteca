package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Boat: ImageVector
    get() {
        if (_Boat != null) {
            return _Boat!!
        }
        _Boat = ImageVector.Builder(
            name = "Boat",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.081f, 0f)
                lineTo(5.833f, 17.686f)
                lineTo(17.15f, 13.93f)
                close()
                moveToRelative(-10.2f, 18.223f)
                lineTo(4.961f, 24f)
                horizontalLineTo(19.14f)
                lineToRelative(2.98f, -5.777f)
                close()
            }
        }.build()
        return _Boat!!
    }

@Suppress("ObjectPropertyName")
private var _Boat: ImageVector? = null
