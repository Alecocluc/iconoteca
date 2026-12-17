package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Squareenix: ImageVector
    get() {
        if (_Squareenix != null) {
            return _Squareenix!!
        }
        _Squareenix = ImageVector.Builder(
            name = "Squareenix",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.723f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(20.554f)
                verticalLineToRelative(-4.496f)
                horizontalLineTo(7.037f)
                verticalLineTo(4.088f)
                horizontalLineToRelative(15.006f)
                verticalLineTo(0f)
                close()
                moveToRelative(9.751f, 9.46f)
                verticalLineToRelative(4.497f)
                horizontalLineToRelative(8.584f)
                verticalLineTo(9.459f)
                close()
            }
        }.build()
        return _Squareenix!!
    }

@Suppress("ObjectPropertyName")
private var _Squareenix: ImageVector? = null
