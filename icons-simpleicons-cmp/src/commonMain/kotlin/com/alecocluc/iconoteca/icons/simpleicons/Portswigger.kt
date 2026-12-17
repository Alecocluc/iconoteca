package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Portswigger: ImageVector
    get() {
        if (_Portswigger != null) {
            return _Portswigger!!
        }
        _Portswigger = ImageVector.Builder(
            name = "Portswigger",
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
                horizontalLineToRelative(10.718f)
                verticalLineToRelative(-3.805f)
                lineToRelative(3.496f, -4.272f)
                horizontalLineToRelative(-3.496f)
                verticalLineToRelative(-5.205f)
                horizontalLineTo(4.427f)
                lineToRelative(6.291f, -7.767f)
                verticalLineTo(0f)
                close()
                moveToRelative(13.282f, 0f)
                verticalLineToRelative(3.884f)
                lineTo(9.786f, 8.155f)
                horizontalLineToRelative(3.496f)
                verticalLineToRelative(5.205f)
                horizontalLineToRelative(6.291f)
                lineToRelative(-6.291f, 7.767f)
                verticalLineTo(24f)
                horizontalLineTo(24f)
                verticalLineTo(0f)
                close()
            }
        }.build()
        return _Portswigger!!
    }

@Suppress("ObjectPropertyName")
private var _Portswigger: ImageVector? = null
