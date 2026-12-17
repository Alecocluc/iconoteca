package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Framer: ImageVector
    get() {
        if (_Framer != null) {
            return _Framer!!
        }
        _Framer = ImageVector.Builder(
            name = "Framer",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 0f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(-8f)
                close()
                moveTo(4f, 8f)
                horizontalLineToRelative(8f)
                lineToRelative(8f, 8f)
                horizontalLineTo(4f)
                close()
                moveTo(4f, 16f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(8f)
                close()
            }
        }.build()
        return _Framer!!
    }

@Suppress("ObjectPropertyName")
private var _Framer: ImageVector? = null
