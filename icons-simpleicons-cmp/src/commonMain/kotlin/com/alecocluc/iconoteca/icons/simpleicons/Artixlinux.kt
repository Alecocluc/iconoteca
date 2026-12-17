package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Artixlinux: ImageVector
    get() {
        if (_Artixlinux != null) {
            return _Artixlinux!!
        }
        _Artixlinux = ImageVector.Builder(
            name = "Artixlinux",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                lineTo(7.873f, 8.462f)
                lineToRelative(11.358f, 6.363f)
                close()
                moveTo(6.626f, 11.018f)
                lineTo(0.295f, 24f)
                lineToRelative(18.788f, -7.762f)
                close()
                moveToRelative(13.846f, 6.352f)
                lineToRelative(-5.926f, 3.402f)
                lineTo(23.706f, 24f)
                close()
            }
        }.build()
        return _Artixlinux!!
    }

@Suppress("ObjectPropertyName")
private var _Artixlinux: ImageVector? = null
