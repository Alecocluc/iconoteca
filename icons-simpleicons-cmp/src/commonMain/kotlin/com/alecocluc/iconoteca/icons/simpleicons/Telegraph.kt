package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Telegraph: ImageVector
    get() {
        if (_Telegraph != null) {
            return _Telegraph!!
        }
        _Telegraph = ImageVector.Builder(
            name = "Telegraph",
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
                moveToRelative(6f, 6f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-4.5f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(-3f)
                verticalLineTo(9f)
                horizontalLineTo(6f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _Telegraph!!
    }

@Suppress("ObjectPropertyName")
private var _Telegraph: ImageVector? = null
