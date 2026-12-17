package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Tvtime: ImageVector
    get() {
        if (_Tvtime != null) {
            return _Tvtime!!
        }
        _Tvtime = ImageVector.Builder(
            name = "Tvtime",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(24f)
                verticalLineTo(0f)
                close()
                moveToRelative(4.8f, 4.8f)
                horizontalLineToRelative(14.4f)
                verticalLineToRelative(4.8f)
                horizontalLineToRelative(-4.8f)
                verticalLineToRelative(9.6f)
                horizontalLineTo(9.6f)
                verticalLineTo(9.6f)
                horizontalLineTo(4.8f)
                close()
            }
        }.build()
        return _Tvtime!!
    }

@Suppress("ObjectPropertyName")
private var _Tvtime: ImageVector? = null
