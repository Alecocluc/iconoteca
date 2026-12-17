package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Notches: ImageVector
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
                moveTo(216.49f, 136.49f)
                lineToRelative(-80f, 80f)
                arcToRelative(12f, 12f, 0f, true, true, -17f, -17f)
                lineToRelative(80f, -80f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, 17f)
                close()
                moveToRelative(-16f, -105f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineToRelative(-152f, 152f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineToRelative(152f, -152f)
                arcTo(12f, 12f, 0f, false, false, 200.49f, 31.51f)
                close()
            }
        }.build()
        return _Notches!!
    }

@Suppress("ObjectPropertyName")
private var _Notches: ImageVector? = null
