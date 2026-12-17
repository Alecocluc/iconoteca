package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.KeyCommand20: ImageVector
    get() {
        if (_KeyCommand20 != null) {
            return _KeyCommand20!!
        }
        _KeyCommand20 = ImageVector.Builder(
            name = "KeyCommand20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 4f)
                curveTo(6.33f, 4f, 7f, 4.67f, 7f, 5.5f)
                verticalLineTo(7f)
                horizontalLineTo(5.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                close()
                moveTo(8f, 7f)
                verticalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, true, false, 5.5f, 8f)
                horizontalLineTo(7f)
                verticalLineToRelative(4f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, true, false, 8f, 14.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 2.5f, -2.5f)
                horizontalLineTo(13f)
                verticalLineTo(8f)
                horizontalLineToRelative(1.5f)
                arcTo(2.5f, 2.5f, 0f, true, false, 12f, 5.5f)
                verticalLineTo(7f)
                horizontalLineTo(8f)
                close()
                moveToRelative(0f, 1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineTo(8f)
                verticalLineTo(8f)
                close()
                moveToRelative(5f, -1f)
                verticalLineTo(5.5f)
                arcTo(1.5f, 1.5f, 0f, true, true, 14.5f, 7f)
                horizontalLineTo(13f)
                close()
                moveToRelative(0f, 6f)
                horizontalLineToRelative(1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -1.5f, 1.5f)
                verticalLineTo(13f)
                close()
                moveToRelative(-6f, 0f)
                verticalLineToRelative(1.5f)
                arcTo(1.5f, 1.5f, 0f, true, true, 5.5f, 13f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _KeyCommand20!!
    }

@Suppress("ObjectPropertyName")
private var _KeyCommand20: ImageVector? = null
