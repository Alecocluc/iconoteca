package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Eight: ImageVector
    get() {
        if (_Eight != null) {
            return _Eight!!
        }
        _Eight = ImageVector.Builder(
            name = "Eight",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.908f, 6.092f)
                arcToRelative(5.908f, 5.908f, 0f, true, false, 0f, 11.816f)
                arcToRelative(5.908f, 5.908f, 0f, false, false, 0f, -11.816f)
                close()
                moveToRelative(9.23f, 0f)
                verticalLineToRelative(2.955f)
                horizontalLineToRelative(5.909f)
                verticalLineTo(6.092f)
                horizontalLineToRelative(-5.908f)
                close()
                moveToRelative(5.909f, 2.955f)
                verticalLineToRelative(5.906f)
                horizontalLineTo(24f)
                verticalLineTo(9.047f)
                horizontalLineToRelative(-2.953f)
                close()
                moveToRelative(0f, 5.906f)
                horizontalLineToRelative(-5.908f)
                verticalLineToRelative(2.955f)
                horizontalLineToRelative(5.908f)
                verticalLineToRelative(-2.955f)
                close()
                moveToRelative(-5.908f, 0f)
                verticalLineTo(9.047f)
                horizontalLineToRelative(-2.953f)
                verticalLineToRelative(5.906f)
                horizontalLineToRelative(2.953f)
                close()
                moveToRelative(-9.23f, -5.906f)
                arcTo(2.956f, 2.956f, 0f, false, true, 8.86f, 12f)
                arcToRelative(2.956f, 2.956f, 0f, false, true, -2.953f, 2.953f)
                arcTo(2.958f, 2.958f, 0f, false, true, 2.953f, 12f)
                arcToRelative(2.958f, 2.958f, 0f, false, true, 2.955f, -2.953f)
                close()
            }
        }.build()
        return _Eight!!
    }

@Suppress("ObjectPropertyName")
private var _Eight: ImageVector? = null
