package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NavigationUnread24: ImageVector
    get() {
        if (_NavigationUnread24 != null) {
            return _NavigationUnread24!!
        }
        _NavigationUnread24 = ImageVector.Builder(
            name = "NavigationUnread24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.25f, 8.5f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, 0f, -5.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 0f, 5.5f)
                close()
                moveToRelative(-3.67f, -2f)
                arcToRelative(3.77f, 3.77f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(2.74f)
                lineToRelative(-0.1f, 0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(12.83f)
                close()
                moveTo(21.25f, 18f)
                horizontalLineTo(2.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(18.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                close()
                moveToRelative(-18.5f, -6.5f)
                horizontalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.49f)
                horizontalLineToRelative(0.1f)
                close()
            }
        }.build()
        return _NavigationUnread24!!
    }

@Suppress("ObjectPropertyName")
private var _NavigationUnread24: ImageVector? = null
