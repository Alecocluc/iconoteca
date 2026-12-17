package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Orange: ImageVector
    get() {
        if (_Orange != null) {
            return _Orange!!
        }
        _Orange = ImageVector.Builder(
            name = "Orange",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(24f)
                horizontalLineTo(0f)
                verticalLineTo(0f)
                close()
                moveToRelative(3.43f, 20.572f)
                horizontalLineToRelative(17.143f)
                verticalLineToRelative(-3.429f)
                horizontalLineTo(3.43f)
                verticalLineToRelative(3.429f)
                close()
            }
        }.build()
        return _Orange!!
    }

@Suppress("ObjectPropertyName")
private var _Orange: ImageVector? = null
