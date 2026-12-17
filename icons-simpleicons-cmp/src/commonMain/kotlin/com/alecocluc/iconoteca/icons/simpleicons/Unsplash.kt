package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Unsplash: ImageVector
    get() {
        if (_Unsplash != null) {
            return _Unsplash!!
        }
        _Unsplash = ImageVector.Builder(
            name = "Unsplash",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 6.75f)
                verticalLineTo(0f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(6.75f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(9f, 3.75f)
                horizontalLineTo(24f)
                verticalLineTo(24f)
                horizontalLineTo(0f)
                verticalLineTo(10.5f)
                horizontalLineToRelative(7.5f)
                verticalLineToRelative(6.75f)
                horizontalLineToRelative(9f)
                verticalLineTo(10.5f)
                close()
            }
        }.build()
        return _Unsplash!!
    }

@Suppress("ObjectPropertyName")
private var _Unsplash: ImageVector? = null
