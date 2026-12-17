package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RectanglePortrait16: ImageVector
    get() {
        if (_RectanglePortrait16 != null) {
            return _RectanglePortrait16!!
        }
        _RectanglePortrait16 = ImageVector.Builder(
            name = "RectanglePortrait16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 12.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 15f)
                horizontalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10.5f, 1f)
                horizontalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 3.5f)
                verticalLineToRelative(9f)
                close()
            }
        }.build()
        return _RectanglePortrait16!!
    }

@Suppress("ObjectPropertyName")
private var _RectanglePortrait16: ImageVector? = null
