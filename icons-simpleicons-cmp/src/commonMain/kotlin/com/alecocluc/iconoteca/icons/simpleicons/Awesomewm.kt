package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Awesomewm: ImageVector
    get() {
        if (_Awesomewm != null) {
            return _Awesomewm!!
        }
        _Awesomewm = ImageVector.Builder(
            name = "Awesomewm",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 24f)
                verticalLineTo(8.25f)
                horizontalLineToRelative(16.5f)
                verticalLineTo(7.5f)
                horizontalLineTo(0f)
                verticalLineTo(0f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(-7.5f)
                verticalLineToRelative(-8.25f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(0.75f)
                horizontalLineToRelative(8.25f)
                verticalLineTo(24f)
                close()
            }
        }.build()
        return _Awesomewm!!
    }

@Suppress("ObjectPropertyName")
private var _Awesomewm: ImageVector? = null
