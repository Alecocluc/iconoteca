package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Notches: ImageVector
    get() {
        if (_Notches != null) {
            return _Notches!!
        }
        _Notches = ImageVector.Builder(
            name = "Notches",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212.24f, 132.24f)
                lineToRelative(-80f, 80f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, -8.48f)
                lineToRelative(80f, -80f)
                arcToRelative(6f, 6f, 0f, true, true, 8.48f, 8.48f)
                close()
                moveToRelative(-16f, -96.48f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 0f)
                lineToRelative(-152f, 152f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, 8.48f)
                lineToRelative(152f, -152f)
                arcTo(6f, 6f, 0f, false, false, 196.24f, 35.76f)
                close()
            }
        }.build()
        return _Notches!!
    }

@Suppress("ObjectPropertyName")
private var _Notches: ImageVector? = null
