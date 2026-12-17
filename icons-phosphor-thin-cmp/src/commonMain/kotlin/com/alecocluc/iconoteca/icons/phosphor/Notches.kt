package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Notches: ImageVector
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
                moveTo(210.83f, 130.83f)
                lineToRelative(-80f, 80f)
                arcToRelative(4f, 4f, 0f, true, true, -5.66f, -5.66f)
                lineToRelative(80f, -80f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, 5.66f)
                close()
                moveToRelative(-16f, -93.66f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 0f)
                lineToRelative(-152f, 152f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineToRelative(152f, -152f)
                arcTo(4f, 4f, 0f, false, false, 194.83f, 37.17f)
                close()
            }
        }.build()
        return _Notches!!
    }

@Suppress("ObjectPropertyName")
private var _Notches: ImageVector? = null
