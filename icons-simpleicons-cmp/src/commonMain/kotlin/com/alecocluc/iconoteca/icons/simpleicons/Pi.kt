package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Pi: ImageVector
    get() {
        if (_Pi != null) {
            return _Pi!!
        }
        _Pi = ImageVector.Builder(
            name = "Pi",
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
                horizontalLineToRelative(6f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-6f)
                horizontalLineTo(6f)
                verticalLineTo(6f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                verticalLineTo(0f)
                close()
                moveToRelative(18f, 12f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(6f)
                verticalLineTo(12f)
                close()
            }
        }.build()
        return _Pi!!
    }

@Suppress("ObjectPropertyName")
private var _Pi: ImageVector? = null
