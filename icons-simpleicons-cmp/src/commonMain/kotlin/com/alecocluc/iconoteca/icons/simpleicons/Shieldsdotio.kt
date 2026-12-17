package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Shieldsdotio: ImageVector
    get() {
        if (_Shieldsdotio != null) {
            return _Shieldsdotio!!
        }
        _Shieldsdotio = ImageVector.Builder(
            name = "Shieldsdotio",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, 5f)
                verticalLineToRelative(14f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, 5f)
                horizontalLineTo(5f)
                lineToRelative(-0.257f, -0.007f)
                arcTo(5f, 5f, 0f, false, true, 0f, 19f)
                verticalLineTo(5f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                close()
                moveToRelative(-7f, 21f)
                horizontalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _Shieldsdotio!!
    }

@Suppress("ObjectPropertyName")
private var _Shieldsdotio: ImageVector? = null
