package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Flipboard: ImageVector
    get() {
        if (_Flipboard != null) {
            return _Flipboard!!
        }
        _Flipboard = ImageVector.Builder(
            name = "Flipboard",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(24f)
                verticalLineTo(0f)
                horizontalLineTo(0f)
                close()
                moveToRelative(19.2f, 9.6f)
                horizontalLineToRelative(-4.8f)
                verticalLineToRelative(4.8f)
                horizontalLineTo(9.6f)
                verticalLineToRelative(4.8f)
                horizontalLineTo(4.8f)
                verticalLineTo(4.8f)
                horizontalLineToRelative(14.4f)
                verticalLineToRelative(4.8f)
                close()
            }
        }.build()
        return _Flipboard!!
    }

@Suppress("ObjectPropertyName")
private var _Flipboard: ImageVector? = null
