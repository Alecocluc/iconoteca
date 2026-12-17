package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Opentui: ImageVector
    get() {
        if (_Opentui != null) {
            return _Opentui!!
        }
        _Opentui = ImageVector.Builder(
            name = "Opentui",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 1.2f)
                verticalLineToRelative(21.6f)
                horizontalLineToRelative(24f)
                verticalLineTo(1.2f)
                close()
                moveToRelative(4.8f, 6f)
                horizontalLineToRelative(3.6f)
                verticalLineToRelative(9.6f)
                horizontalLineTo(4.8f)
                close()
            }
        }.build()
        return _Opentui!!
    }

@Suppress("ObjectPropertyName")
private var _Opentui: ImageVector? = null
