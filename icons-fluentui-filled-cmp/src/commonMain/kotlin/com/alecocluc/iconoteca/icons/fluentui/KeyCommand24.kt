package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.KeyCommand24: ImageVector
    get() {
        if (_KeyCommand24 != null) {
            return _KeyCommand24!!
        }
        _KeyCommand24 = ImageVector.Builder(
            name = "KeyCommand24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 5f)
                curveTo(7.33f, 5f, 8f, 5.67f, 8f, 6.5f)
                verticalLineTo(8f)
                horizontalLineTo(6.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                close()
                moveTo(10f, 8f)
                verticalLineTo(6.5f)
                arcTo(3.5f, 3.5f, 0f, true, false, 6.5f, 10f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                horizontalLineTo(6.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 3.5f, 3.5f)
                verticalLineTo(16f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 3.5f, -3.5f)
                horizontalLineTo(16f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(1.5f)
                arcTo(3.5f, 3.5f, 0f, true, false, 14f, 6.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(0f, 2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(6f, -2f)
                verticalLineTo(6.5f)
                arcTo(1.5f, 1.5f, 0f, true, true, 17.5f, 8f)
                horizontalLineTo(16f)
                close()
                moveToRelative(0f, 8f)
                horizontalLineToRelative(1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -1.5f, 1.5f)
                verticalLineTo(16f)
                close()
                moveToRelative(-8f, 0f)
                verticalLineToRelative(1.5f)
                arcTo(1.5f, 1.5f, 0f, true, true, 6.5f, 16f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _KeyCommand24!!
    }

@Suppress("ObjectPropertyName")
private var _KeyCommand24: ImageVector? = null
