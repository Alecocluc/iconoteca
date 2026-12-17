package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Nanostores: ImageVector
    get() {
        if (_Nanostores != null) {
            return _Nanostores!!
        }
        _Nanostores = ImageVector.Builder(
            name = "Nanostores",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.708f, 24f)
                lineTo(0.6f, 14.822f)
                lineToRelative(7.679f, -2.995f)
                lineToRelative(11.235f, 7.867f)
                lineTo(13.708f, 24f)
                close()
                moveTo(10.292f, 0f)
                lineTo(23.4f, 9.178f)
                lineToRelative(-7.679f, 2.995f)
                lineTo(4.486f, 4.306f)
                lineTo(10.292f, 0f)
                close()
            }
        }.build()
        return _Nanostores!!
    }

@Suppress("ObjectPropertyName")
private var _Nanostores: ImageVector? = null
