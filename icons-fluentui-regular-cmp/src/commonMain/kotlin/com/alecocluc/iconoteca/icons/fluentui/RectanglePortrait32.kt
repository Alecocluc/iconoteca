package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RectanglePortrait32: ImageVector
    get() {
        if (_RectanglePortrait32 != null) {
            return _RectanglePortrait32!!
        }
        _RectanglePortrait32 = ImageVector.Builder(
            name = "RectanglePortrait32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 30f)
                arcTo(4.5f, 4.5f, 0f, false, true, 4f, 25.5f)
                verticalLineToRelative(-19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 8.5f, 2f)
                horizontalLineToRelative(15f)
                arcTo(4.5f, 4.5f, 0f, false, true, 28f, 6.5f)
                verticalLineToRelative(19f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-15f)
                close()
                moveTo(6f, 25.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8.5f, 28f)
                horizontalLineToRelative(15f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-19f)
                arcTo(2.5f, 2.5f, 0f, false, false, 23.5f, 4f)
                horizontalLineToRelative(-15f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6f, 6.5f)
                verticalLineToRelative(19f)
                close()
            }
        }.build()
        return _RectanglePortrait32!!
    }

@Suppress("ObjectPropertyName")
private var _RectanglePortrait32: ImageVector? = null
