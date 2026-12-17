package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Games20: ImageVector
    get() {
        if (_Games20 != null) {
            return _Games20!!
        }
        _Games20 = ImageVector.Builder(
            name = "Games20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(9f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(7f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(10f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(6f)
                verticalLineTo(7.5f)
                close()
                moveToRelative(9f, 0.5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(-3f, 4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveTo(2f, 9.5f)
                arcTo(5.5f, 5.5f, 0f, false, true, 7.5f, 4f)
                horizontalLineToRelative(5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                horizontalLineToRelative(-5f)
                arcTo(5.5f, 5.5f, 0f, false, true, 2f, 9.5f)
                close()
                moveTo(7.5f, 5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                horizontalLineToRelative(5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _Games20!!
    }

@Suppress("ObjectPropertyName")
private var _Games20: ImageVector? = null
