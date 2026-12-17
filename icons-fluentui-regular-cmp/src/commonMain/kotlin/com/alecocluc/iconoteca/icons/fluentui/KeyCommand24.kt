package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.KeyCommand24: ImageVector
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
                moveTo(6.25f, 4.5f)
                curveTo(7.22f, 4.5f, 8f, 5.28f, 8f, 6.25f)
                verticalLineTo(8f)
                horizontalLineTo(6.25f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0f, -3.5f)
                close()
                moveTo(9.5f, 8f)
                verticalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, true, false, 6.25f, 9.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(5f)
                horizontalLineTo(6.25f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, 3.25f, 3.25f)
                verticalLineTo(16f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(1.75f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, 3.25f, -3.25f)
                horizontalLineTo(16f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(1.75f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, -3.25f, -3.25f)
                verticalLineTo(8f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-5f)
                close()
                moveTo(16f, 8f)
                verticalLineTo(6.25f)
                arcTo(1.75f, 1.75f, 0f, true, true, 17.75f, 8f)
                horizontalLineTo(16f)
                close()
                moveToRelative(0f, 8f)
                horizontalLineToRelative(1.75f)
                arcTo(1.75f, 1.75f, 0f, true, true, 16f, 17.75f)
                verticalLineTo(16f)
                close()
                moveToRelative(-8f, 0f)
                verticalLineToRelative(1.75f)
                arcTo(1.75f, 1.75f, 0f, true, true, 6.25f, 16f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _KeyCommand24!!
    }

@Suppress("ObjectPropertyName")
private var _KeyCommand24: ImageVector? = null
