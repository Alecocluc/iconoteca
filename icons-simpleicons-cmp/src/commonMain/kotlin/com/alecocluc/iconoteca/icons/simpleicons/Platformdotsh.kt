package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Platformdotsh: ImageVector
    get() {
        if (_Platformdotsh != null) {
            return _Platformdotsh!!
        }
        _Platformdotsh = ImageVector.Builder(
            name = "Platformdotsh",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 0f)
                horizontalLineTo(0f)
                verticalLineToRelative(9.541f)
                horizontalLineToRelative(24f)
                verticalLineTo(0f)
                close()
                moveTo(24f, 20.755f)
                horizontalLineTo(0f)
                verticalLineTo(24f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(-3.245f)
                close()
                moveTo(0f, 12.618f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(4.892f)
                horizontalLineTo(0f)
                verticalLineToRelative(-4.892f)
                close()
            }
        }.build()
        return _Platformdotsh!!
    }

@Suppress("ObjectPropertyName")
private var _Platformdotsh: ImageVector? = null
