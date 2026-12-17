package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Suckless: ImageVector
    get() {
        if (_Suckless != null) {
            return _Suckless!!
        }
        _Suckless = ImageVector.Builder(
            name = "Suckless",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 4f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(4f)
                horizontalLineTo(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(10f)
                horizontalLineTo(0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(-2f)
                horizontalLineTo(0f)
                close()
            }
        }.build()
        return _Suckless!!
    }

@Suppress("ObjectPropertyName")
private var _Suckless: ImageVector? = null
