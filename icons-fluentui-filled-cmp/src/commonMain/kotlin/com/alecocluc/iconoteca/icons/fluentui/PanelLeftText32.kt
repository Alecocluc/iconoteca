package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PanelLeftText32: ImageVector
    get() {
        if (_PanelLeftText32 != null) {
            return _PanelLeftText32!!
        }
        _PanelLeftText32 = ImageVector.Builder(
            name = "PanelLeftText32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 4f)
                horizontalLineToRelative(19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 30f, 8.5f)
                verticalLineToRelative(15f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 23.5f)
                verticalLineToRelative(-15f)
                close()
                moveTo(25.5f, 6f)
                horizontalLineTo(13f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(12.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-15f)
                arcTo(2.5f, 2.5f, 0f, false, false, 25.5f, 6f)
                close()
                moveToRelative(-19f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(-1f, 7f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
                moveToRelative(0f, 6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
            }
        }.build()
        return _PanelLeftText32!!
    }

@Suppress("ObjectPropertyName")
private var _PanelLeftText32: ImageVector? = null
