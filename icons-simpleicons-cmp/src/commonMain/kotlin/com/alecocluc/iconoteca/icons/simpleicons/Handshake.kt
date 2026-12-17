package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Handshake: ImageVector
    get() {
        if (_Handshake != null) {
            return _Handshake!!
        }
        _Handshake = ImageVector.Builder(
            name = "Handshake",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.728f, 0f)
                lineTo(16.49f, 24f)
                horizontalLineToRelative(-4.583f)
                lineToRelative(1.87f, -10.532f)
                lineToRelative(-4.743f, 3.893f)
                lineTo(7.856f, 24f)
                horizontalLineTo(3.272f)
                lineTo(7.51f, 0f)
                horizontalLineToRelative(4.582f)
                lineTo(9.806f, 13.012f)
                lineToRelative(4.729f, -3.862f)
                lineTo(16.145f, 0f)
                horizontalLineToRelative(4.583f)
                close()
            }
        }.build()
        return _Handshake!!
    }

@Suppress("ObjectPropertyName")
private var _Handshake: ImageVector? = null
