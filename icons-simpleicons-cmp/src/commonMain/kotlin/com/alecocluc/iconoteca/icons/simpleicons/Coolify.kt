package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Coolify: ImageVector
    get() {
        if (_Coolify != null) {
            return _Coolify!!
        }
        _Coolify = ImageVector.Builder(
            name = "Coolify",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.364f, 4.364f)
                verticalLineTo(0f)
                horizontalLineToRelative(17.454f)
                verticalLineToRelative(4.364f)
                close()
                moveToRelative(0f, 13.09f)
                horizontalLineTo(0f)
                verticalLineTo(4.365f)
                horizontalLineToRelative(4.364f)
                close()
                moveToRelative(0f, 0f)
                horizontalLineToRelative(17.454f)
                verticalLineToRelative(4.364f)
                horizontalLineTo(4.364f)
                close()
                moveTo(6.545f, 6.546f)
                verticalLineToRelative(-1.7f)
                horizontalLineTo(22.3f)
                verticalLineTo(2.182f)
                horizontalLineTo(24f)
                verticalLineToRelative(4.363f)
                close()
                moveToRelative(0f, 0f)
                verticalLineToRelative(10.4f)
                horizontalLineToRelative(-1.7f)
                verticalLineToRelative(-10.4f)
                close()
                moveTo(3.882f, 17.936f)
                verticalLineToRelative(1.7f)
                horizontalLineToRelative(-1.7f)
                verticalLineToRelative(-1.7f)
                close()
                moveTo(24f, 24f)
                horizontalLineTo(6.545f)
                verticalLineToRelative(-1.7f)
                horizontalLineTo(22.3f)
                verticalLineToRelative(-2.664f)
                horizontalLineTo(24f)
                close()
            }
        }.build()
        return _Coolify!!
    }

@Suppress("ObjectPropertyName")
private var _Coolify: ImageVector? = null
