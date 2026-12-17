package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TabInPrivate20: ImageVector
    get() {
        if (_TabInPrivate20 != null) {
            return _TabInPrivate20!!
        }
        _TabInPrivate20 = ImageVector.Builder(
            name = "TabInPrivate20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 3f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                close()
                moveToRelative(-1f, 2.5f)
                verticalLineToRelative(1.3f)
                lineToRelative(2.3f, -2.3f)
                horizontalLineTo(5.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
                moveToRelative(0f, 2.7f)
                verticalLineToRelative(2.6f)
                lineToRelative(6.3f, -6.3f)
                horizontalLineTo(8.2f)
                lineTo(4.5f, 8.2f)
                close()
                moveToRelative(7.7f, -3.7f)
                lineToRelative(-7.7f, 7.7f)
                verticalLineToRelative(2.3f)
                arcToRelative(1f, 1f, 0f, false, false, 0.03f, 0.26f)
                lineTo(14.76f, 4.53f)
                arcToRelative(1f, 1f, 0f, false, false, -0.26f, -0.03f)
                horizontalLineToRelative(-2.3f)
                close()
                moveToRelative(3.27f, 0.74f)
                lineTo(5.24f, 15.47f)
                arcToRelative(1f, 1f, 0f, false, false, 0.26f, 0.03f)
                horizontalLineToRelative(2.3f)
                lineToRelative(7.7f, -7.7f)
                verticalLineTo(5.5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.03f, -0.26f)
                close()
                moveToRelative(0.03f, 3.97f)
                lineTo(9.2f, 15.5f)
                horizontalLineToRelative(2.6f)
                lineToRelative(3.7f, -3.7f)
                verticalLineTo(9.2f)
                close()
                moveToRelative(0f, 4f)
                lineToRelative(-2.3f, 2.29f)
                horizontalLineToRelative(1.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-1.3f)
                close()
            }
        }.build()
        return _TabInPrivate20!!
    }

@Suppress("ObjectPropertyName")
private var _TabInPrivate20: ImageVector? = null
