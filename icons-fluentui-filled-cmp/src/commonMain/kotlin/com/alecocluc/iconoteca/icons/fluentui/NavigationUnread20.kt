package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NavigationUnread20: ImageVector
    get() {
        if (_NavigationUnread20 != null) {
            return _NavigationUnread20!!
        }
        _NavigationUnread20 = ImageVector.Builder(
            name = "NavigationUnread20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(17.98f, 4.57f)
                lineToRelative(0.02f, -0.32f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, -0.28f, 1.08f)
                curveToRelative(0.13f, -0.24f, 0.22f, -0.5f, 0.26f, -0.76f)
                close()
                moveTo(2.75f, 4f)
                horizontalLineToRelative(9.76f)
                arcToRelative(3.28f, 3.28f, 0f, false, false, 0.24f, 1.5f)
                horizontalLineToRelative(-10f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveTo(2f, 9.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(14.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(2.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 2f, 9.75f)
                close()
                moveTo(2.75f, 14f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(14.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(2.75f)
                close()
            }
        }.build()
        return _NavigationUnread20!!
    }

@Suppress("ObjectPropertyName")
private var _NavigationUnread20: ImageVector? = null
