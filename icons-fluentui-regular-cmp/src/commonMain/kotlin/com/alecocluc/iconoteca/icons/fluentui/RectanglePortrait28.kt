package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RectanglePortrait28: ImageVector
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
                moveTo(7.75f, 26f)
                arcTo(3.75f, 3.75f, 0f, false, true, 4f, 22.25f)
                verticalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 7.75f, 2f)
                horizontalLineToRelative(12.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 24f, 5.75f)
                verticalLineToRelative(16.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 20.25f, 26f)
                horizontalLineTo(7.75f)
                close()
                moveTo(5.5f, 22.25f)
                curveToRelative(0f, 1.24f, 1.01f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(12.5f)
                curveToRelative(1.25f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(5.75f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(7.75f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(16.5f)
                close()
            }
        }.build()
        return _RectanglePortrait28!!
    }

@Suppress("ObjectPropertyName")
private var _RectanglePortrait28: ImageVector? = null
