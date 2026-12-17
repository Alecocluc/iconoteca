package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Griddotai: ImageVector
    get() {
        if (_Griddotai != null) {
            return _Griddotai!!
        }
        _Griddotai = ImageVector.Builder(
            name = "Griddotai",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.732f, 9.091f)
                verticalLineToRelative(-3.52f)
                horizontalLineTo(6.506f)
                verticalLineToRelative(12.816f)
                horizontalLineToRelative(5.612f)
                verticalLineToRelative(-5.613f)
                horizontalLineToRelative(11.226f)
                verticalLineTo(24f)
                horizontalLineToRelative(-5.613f)
                verticalLineToRelative(-5.613f)
                horizontalLineTo(12.12f)
                verticalLineTo(24f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(6.965f, 6.965f, 0f, false, true, -6.964f, -6.964f)
                verticalLineTo(6.966f)
                arcTo(6.966f, 6.966f, 0f, false, true, 7.619f, 0f)
                horizontalLineToRelative(8.762f)
                arcToRelative(6.965f, 6.965f, 0f, false, true, 6.964f, 6.964f)
                verticalLineToRelative(2.127f)
                horizontalLineToRelative(-5.613f)
                close()
            }
        }.build()
        return _Griddotai!!
    }

@Suppress("ObjectPropertyName")
private var _Griddotai: ImageVector? = null
