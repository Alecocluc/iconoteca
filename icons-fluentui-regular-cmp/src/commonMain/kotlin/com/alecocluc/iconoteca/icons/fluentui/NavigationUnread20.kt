package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NavigationUnread20: ImageVector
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
                moveTo(18f, 4.42f)
                verticalLineToRelative(-0.17f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, -0.05f, 0.46f)
                curveToRelative(0.02f, -0.1f, 0.04f, -0.2f, 0.04f, -0.29f)
                close()
                moveTo(2.5f, 4f)
                horizontalLineToRelative(10f)
                arcToRelative(3.28f, 3.28f, 0f, false, false, 0.09f, 1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveTo(2f, 9.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(0.5f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-15f)
                close()
            }
        }.build()
        return _NavigationUnread20!!
    }

@Suppress("ObjectPropertyName")
private var _NavigationUnread20: ImageVector? = null
