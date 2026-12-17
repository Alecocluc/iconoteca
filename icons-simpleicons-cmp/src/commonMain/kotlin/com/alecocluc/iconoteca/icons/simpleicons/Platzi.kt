package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Platzi: ImageVector
    get() {
        if (_Platzi != null) {
            return _Platzi!!
        }
        _Platzi = ImageVector.Builder(
            name = "Platzi",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.6392f, 1.127f)
                lineTo(2.486f, 9.282f)
                arcToRelative(3.842f, 3.842f, 0f, false, false, 0f, 5.4361f)
                lineToRelative(8.1552f, 8.1552f)
                arcToRelative(3.842f, 3.842f, 0f, false, false, 5.4361f, 0f)
                lineToRelative(2.719f, -2.718f)
                lineToRelative(-2.719f, -2.7181f)
                lineToRelative(-2.718f, 2.718f)
                lineToRelative(-8.1562f, -8.1551f)
                lineToRelative(8.1552f, -8.1552f)
                lineToRelative(5.437f, 5.4371f)
                lineToRelative(-5.437f, 5.4361f)
                lineToRelative(2.718f, 2.719f)
                lineToRelative(5.4371f, -5.437f)
                arcToRelative(3.842f, 3.842f, 0f, false, false, 0f, -5.4372f)
                lineToRelative(-5.448f, -5.436f)
                arcToRelative(3.828f, 3.828f, 0f, false, false, -5.4252f, 0f)
                close()
            }
        }.build()
        return _Platzi!!
    }

@Suppress("ObjectPropertyName")
private var _Platzi: ImageVector? = null
