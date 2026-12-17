package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.KeyCommand16: ImageVector
    get() {
        if (_KeyCommand16 != null) {
            return _KeyCommand16!!
        }
        _KeyCommand16 = ImageVector.Builder(
            name = "KeyCommand16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 4f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(4f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, true, true, 2f, 2f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, true, true, -2f, 2f)
                verticalLineToRelative(-1f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, true, true, -2f, -2f)
                horizontalLineToRelative(1f)
                verticalLineTo(6f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, true, true, 2f, -2f)
                close()
                moveTo(5f, 5f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, -1f, 1f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(5f, 5f)
                verticalLineTo(6f)
                horizontalLineTo(6f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(1f, 1f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, false, 1f, -1f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(1f, -6f)
                arcToRelative(1f, 1f, 0f, true, false, -1f, -1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(-7f, 6f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, 1f, 1f)
                verticalLineToRelative(-1f)
                close()
            }
        }.build()
        return _KeyCommand16!!
    }

@Suppress("ObjectPropertyName")
private var _KeyCommand16: ImageVector? = null
