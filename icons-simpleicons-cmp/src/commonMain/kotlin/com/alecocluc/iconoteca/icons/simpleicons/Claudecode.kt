package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Claudecode: ImageVector
    get() {
        if (_Claudecode != null) {
            return _Claudecode!!
        }
        _Claudecode = ImageVector.Builder(
            name = "Claudecode",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 10.5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(3f)
                horizontalLineTo(18f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(3f)
                horizontalLineTo(15f)
                verticalLineToRelative(-3f)
                horizontalLineTo(9f)
                verticalLineToRelative(3f)
                horizontalLineTo(7.5f)
                verticalLineToRelative(-3f)
                horizontalLineTo(6f)
                verticalLineToRelative(3f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(-3f)
                horizontalLineTo(3f)
                verticalLineToRelative(-3f)
                horizontalLineTo(0f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(18f)
                close()
                moveToRelative(-15f, 0f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-3f)
                horizontalLineTo(6f)
                close()
                moveToRelative(10.5f, 0f)
                horizontalLineTo(18f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _Claudecode!!
    }

@Suppress("ObjectPropertyName")
private var _Claudecode: ImageVector? = null
