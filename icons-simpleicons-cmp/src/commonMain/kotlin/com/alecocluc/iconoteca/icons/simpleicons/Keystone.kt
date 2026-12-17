package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Keystone: ImageVector
    get() {
        if (_Keystone != null) {
            return _Keystone!!
        }
        _Keystone = ImageVector.Builder(
            name = "Keystone",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 0f)
                arcTo(4.5f, 4.5f, 0f, false, false, 0f, 4.5f)
                verticalLineToRelative(15f)
                arcTo(4.5f, 4.5f, 0f, false, false, 4.5f, 24f)
                horizontalLineToRelative(15f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-15f)
                arcTo(4.5f, 4.5f, 0f, false, false, 19.5f, 0f)
                close()
                moveToRelative(5.47f, 14.789f)
                verticalLineToRelative(3.586f)
                horizontalLineTo(6.744f)
                verticalLineTo(5.692f)
                horizontalLineTo(9.97f)
                verticalLineToRelative(5.45f)
                horizontalLineToRelative(0.167f)
                lineToRelative(4.218f, -5.45f)
                horizontalLineToRelative(3.463f)
                lineToRelative(-4.385f, 5.599f)
                lineToRelative(4.64f, 7.084f)
                horizontalLineToRelative(-3.788f)
                lineToRelative(-3.2f, -5.001f)
                close()
            }
        }.build()
        return _Keystone!!
    }

@Suppress("ObjectPropertyName")
private var _Keystone: ImageVector? = null
