package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NavigationUnread24: ImageVector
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
                moveTo(15.71f, 7f)
                arcToRelative(3.74f, 3.74f, 0f, false, true, -0.14f, -2f)
                horizontalLineTo(2.88f)
                arcTo(1f, 1f, 0f, false, false, 3f, 7f)
                horizontalLineToRelative(12.71f)
                close()
                moveTo(21f, 17f)
                horizontalLineTo(2.88f)
                arcTo(1f, 1f, 0f, false, false, 3f, 19f)
                horizontalLineToRelative(18.12f)
                arcToRelative(1f, 1f, 0f, false, false, -0.12f, -2f)
                close()
                moveTo(3f, 11f)
                horizontalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(3f)
                close()
            }
        }.build()
        return _NavigationUnread24!!
    }

@Suppress("ObjectPropertyName")
private var _NavigationUnread24: ImageVector? = null
