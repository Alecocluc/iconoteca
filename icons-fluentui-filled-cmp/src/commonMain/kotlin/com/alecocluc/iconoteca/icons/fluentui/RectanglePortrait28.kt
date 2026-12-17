package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RectanglePortrait28: ImageVector
    get() {
        if (_RectanglePortrait28 != null) {
            return _RectanglePortrait28!!
        }
        _RectanglePortrait28 = ImageVector.Builder(
            name = "RectanglePortrait28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 22.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 7.75f, 26f)
                horizontalLineToRelative(12.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 24f, 22.25f)
                verticalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 20.25f, 2f)
                horizontalLineTo(7.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 4f, 5.75f)
                verticalLineToRelative(16.5f)
                close()
            }
        }.build()
        return _RectanglePortrait28!!
    }

@Suppress("ObjectPropertyName")
private var _RectanglePortrait28: ImageVector? = null
