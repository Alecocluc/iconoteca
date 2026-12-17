package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Gamemaker: ImageVector
    get() {
        if (_Gamemaker != null) {
            return _Gamemaker!!
        }
        _Gamemaker = ImageVector.Builder(
            name = "Gamemaker",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0.012f, 11.994f)
                lineTo(12.006f, 0f)
                lineToRelative(11.982f, 12.006f)
                horizontalLineToRelative(-6.831f)
                lineToRelative(-5.163f, -5.151f)
                lineToRelative(-5.151f, 5.151f)
                lineToRelative(5.163f, 5.151f)
                verticalLineToRelative(-5.151f)
                horizontalLineToRelative(5.151f)
                verticalLineToRelative(6.903f)
                lineTo(12.006f, 24f)
                close()
            }
        }.build()
        return _Gamemaker!!
    }

@Suppress("ObjectPropertyName")
private var _Gamemaker: ImageVector? = null
