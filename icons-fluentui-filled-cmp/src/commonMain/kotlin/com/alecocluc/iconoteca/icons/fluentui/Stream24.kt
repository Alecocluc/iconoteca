package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Stream24: ImageVector
    get() {
        if (_Stream24 != null) {
            return _Stream24!!
        }
        _Stream24 = ImageVector.Builder(
            name = "Stream24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 11f)
                arcToRelative(7f, 7f, 0f, false, true, 7f, -7f)
                horizontalLineToRelative(1.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(16f)
                arcToRelative(9f, 9f, 0f, false, false, -9f, 9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(3f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                close()
                moveToRelative(8f, -3f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(4f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(1f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                arcToRelative(9f, 9f, 0f, false, true, -9f, 9f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(2f)
                arcToRelative(7f, 7f, 0f, false, false, 7f, -7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _Stream24!!
    }

@Suppress("ObjectPropertyName")
private var _Stream24: ImageVector? = null
