package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.KeyCommand16: ImageVector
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
                moveTo(1.5f, 4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(3f)
                verticalLineTo(4f)
                arcTo(2.5f, 2.5f, 0f, true, true, 12f, 6.5f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(1f)
                arcTo(2.5f, 2.5f, 0f, true, true, 9.5f, 12f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(1f)
                arcTo(2.5f, 2.5f, 0f, true, true, 4f, 9.5f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-3f)
                horizontalLineTo(4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1.5f, 4f)
                close()
                moveToRelative(9.5f, 7f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, false, 1f, -1f)
                horizontalLineToRelative(-1f)
                close()
                moveTo(9.5f, 9.5f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                close()
                moveTo(12f, 5f)
                arcToRelative(1f, 1f, 0f, true, false, -1f, -1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(-7f, 6f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, 1f, 1f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(0f, -7f)
                arcToRelative(1f, 1f, 0f, true, false, -1f, 1f)
                horizontalLineToRelative(1f)
                verticalLineTo(4f)
                close()
            }
        }.build()
        return _KeyCommand16!!
    }

@Suppress("ObjectPropertyName")
private var _KeyCommand16: ImageVector? = null
