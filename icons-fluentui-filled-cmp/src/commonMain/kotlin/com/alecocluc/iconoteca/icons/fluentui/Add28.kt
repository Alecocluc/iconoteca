package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Add28: ImageVector
    get() {
        if (_Add28 != null) {
            return _Add28!!
        }
        _Add28 = ImageVector.Builder(
            name = "Add28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 13f)
                horizontalLineToRelative(-9f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(9f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                close()
            }
        }.build()
        return _Add28!!
    }

@Suppress("ObjectPropertyName")
private var _Add28: ImageVector? = null
