package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Scrimba: ImageVector
    get() {
        if (_Scrimba != null) {
            return _Scrimba!!
        }
        _Scrimba = ImageVector.Builder(
            name = "Scrimba",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 6.222f)
                arcToRelative(2.222f, 2.222f, 0f, false, true, -2.222f, 2.222f)
                horizontalLineToRelative(-8.89f)
                arcToRelative(2.222f, 2.222f, 0f, false, true, 0f, -4.444f)
                horizontalLineToRelative(8.89f)
                curveTo(23.005f, 4f, 24f, 4.995f, 24f, 6.222f)
                close()
                moveToRelative(-7.333f, 9.334f)
                horizontalLineToRelative(-8.89f)
                arcToRelative(2.222f, 2.222f, 0f, false, false, 0f, 4.444f)
                horizontalLineToRelative(8.89f)
                arcToRelative(2.222f, 2.222f, 0f, false, false, 0f, -4.444f)
                close()
                moveToRelative(0f, -5.778f)
                horizontalLineTo(13.11f)
                arcToRelative(2.222f, 2.222f, 0f, false, false, 0f, 4.444f)
                horizontalLineToRelative(3.556f)
                arcToRelative(2.222f, 2.222f, 0f, false, false, 0f, -4.444f)
                close()
                moveTo(2.222f, 15.556f)
                arcToRelative(2.222f, 2.222f, 0f, true, false, 0f, 4.444f)
                arcToRelative(2.222f, 2.222f, 0f, false, false, 0f, -4.444f)
                close()
            }
        }.build()
        return _Scrimba!!
    }

@Suppress("ObjectPropertyName")
private var _Scrimba: ImageVector? = null
