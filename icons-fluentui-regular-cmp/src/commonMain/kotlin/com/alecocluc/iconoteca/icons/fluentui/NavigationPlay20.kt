package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NavigationPlay20: ImageVector
    get() {
        if (_NavigationPlay20 != null) {
            return _NavigationPlay20!!
        }
        _NavigationPlay20 = ImageVector.Builder(
            name = "NavigationPlay20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-15f)
                close()
                moveToRelative(0f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(8.76f)
                curveToRelative(0.31f, -0.38f, 0.67f, -0.72f, 1.08f, -1f)
                horizontalLineTo(2.5f)
                close()
                moveToRelative(7.7f, 6f)
                curveToRelative(-0.08f, -0.32f, -0.15f, -0.66f, -0.18f, -1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(7.7f)
                close()
                moveToRelative(9.8f, -1.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.29f, -0.44f)
                lineToRelative(-2.97f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.74f, 0.44f)
                verticalLineToRelative(3.3f)
                curveToRelative(0f, 0.38f, 0.41f, 0.62f, 0.74f, 0.44f)
                lineToRelative(2.97f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.88f)
                close()
            }
        }.build()
        return _NavigationPlay20!!
    }

@Suppress("ObjectPropertyName")
private var _NavigationPlay20: ImageVector? = null
